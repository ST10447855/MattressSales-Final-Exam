/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package mattresssales;

import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import javax.swing.BorderFactory;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

/**
 *
 * @author dzivh
 */
public class MattressSalesGUI extends JFrame {

    

    
    private JTextField txtCustomerName, txtPrice;
    private JComboBox<String> cmbProducts;
    private JTextArea txtAreaResults;

    public MattressSalesGUI() {
        // Frame Settings
        setTitle("Product App");
        setSize(460, 480);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        // --- MENU SYSTEM ---
        JMenuBar menuBar = new JMenuBar();

        // 1. File > Exit
        JMenu menuFile = new JMenu("File");
        JMenuItem itemExit = new JMenuItem("Exit");
        itemExit.addActionListener(e -> System.exit(0));
        menuFile.add(itemExit);

        // 2. Tools > Process & Clear
        JMenu menuTools = new JMenu("Tools");
        JMenuItem itemProcess = new JMenuItem("Process");
        itemProcess.addActionListener(e -> processAndSaveSalesData());

        JMenuItem itemClear = new JMenuItem("Clear");
        itemClear.addActionListener(e -> clearFields());

        menuTools.add(itemProcess);
        menuTools.add(itemClear);

        menuBar.add(menuFile);
        menuBar.add(menuTools);
        setJMenuBar(menuBar);

        // --- GUI COMPONENTS (Matching your screenshot) ---
        JLabel lblCustomerName = new JLabel("Customer Name:");
        lblCustomerName.setBounds(30, 30, 120, 25);
        add(lblCustomerName);

        txtCustomerName = new JTextField();
        txtCustomerName.setBounds(160, 30, 240, 25);
        add(txtCustomerName);

        JLabel lblSelectProduct = new JLabel("Select Product:");
        lblSelectProduct.setBounds(30, 80, 120, 25);
        add(lblSelectProduct);

        String[] products = {
            "Cozy Nights Monarch mattress", 
            "Restonic Barbados mattress", 
            "Sealy Phuket mattress"
        };
        cmbProducts = new JComboBox<>(products);
        cmbProducts.setBounds(160, 80, 240, 25);
        add(cmbProducts);

        JLabel lblEnterPrice = new JLabel("Enter Price:");
        lblEnterPrice.setBounds(30, 130, 120, 25);
        add(lblEnterPrice);

        txtPrice = new JTextField();
        txtPrice.setBounds(160, 130, 240, 25);
        add(txtPrice);

        // Results Display Area
        txtAreaResults = new JTextArea();
        txtAreaResults.setBounds(30, 180, 370, 150);
        txtAreaResults.setEditable(false);
        txtAreaResults.setBorder(BorderFactory.createEtchedBorder());
        add(txtAreaResults);

        // Process Button
        JButton btnProcess = new JButton("Process");
        btnProcess.setBounds(30, 350, 110, 30);
        btnProcess.addActionListener(e -> processAndSaveSalesData());
        add(btnProcess);

        // Clear Button
        JButton btnClear = new JButton("Clear");
        btnClear.setBounds(290, 350, 110, 30);
        btnClear.addActionListener(e -> clearFields());
        add(btnClear);
    }

    private void processAndSaveSalesData() {
        try {
            String customerName = txtCustomerName.getText().trim();
            String productName = (String) cmbProducts.getSelectedItem();
            
            if (customerName.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter the customer name.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            double price = Double.parseDouble(txtPrice.getText().trim());

            // Using the calculation logic structure
            lProductCalculations calc = new ProductCalculations(customerName, productName, price);

            double vat = calc.GetVat();
            double commission = calc.GetCommission();
            double totalSaleAmount = calc.GetTotal();

            // Display results in text area
            String report = String.format(
                " Customer Name       : %s\n" +
                " Product Name        : %s\n" +
                " Base Price          : R %.2f\n" +
                " VAT (15%)           : R %.2f\n" +
                " Commission (5%)     : R %.2f\n" +
                " Total Sale Amount   : R %.2f",
                customerName, productName, price, vat, commission, totalSaleAmount
            );
            txtAreaResults.setText(report);

            // Save details to text file
            saveToFile(customerName, productName, price, vat, commission, totalSaleAmount);

            JOptionPane.showMessageDialog(this, "Data successfully processed and saved!", "Success", JOptionPane.INFORMATION_MESSAGE);

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid numeric value for the price.", "Invalid Input", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void saveToFile(String customer, String product, double price, double vat, double commission, double total) {
        try (PrintWriter writer = new PrintWriter(new FileWriter("sales_report.txt", true))) {
            writer.println("--- Mattress Sale Record ---");
            writer.println("Customer Name     : " + customer);
            writer.println("Product Name      : " + product);
            writer.println("Price             : " + price);
            writer.println("VAT (15%)         : " + vat);
            writer.println("Commission (5%)   : " + commission);
            writer.println("Total Sale Amount : " + total);
            writer.println("----------------------------");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error saving file: " + e.getMessage(), "File Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void clearFields() {
        txtCustomerName.setText("");
        txtPrice.setText("");
        txtAreaResults.setText("");
        cmbProducts.setSelectedIndex(0);
        txtCustomerName.requestFocus();
    }

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new MattressSalesGUI().setVisible(true));
    }
}
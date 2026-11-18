/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mattresssales;

/**
 *
 * @author dzivh
 */


public class ProductCalculations implements lProductCalculations {

    private String customerName;
    private String productName;
    private double price;

    public ProductCalculations(String customerName, String productName, double price) {
        this.customerName = customerName;
        this.productName = productName;
        this.price = price;
    }

    @Override
    public double GetVat() {
        // VAT: 15% of the product price
        return price * 0.15;
    }

    @Override
    public double GetCommission() {
        // Commission: 5% of the product price
        return price * 0.05;
    }

    @Override
    public double GetTotal() {
        // Total Sale Amount: Price + VAT + Commission
        return price + GetVat() + GetCommission();
    }

    public String getCustomerName() { return customerName; }
    public String getProductName() { return productName; }
    public double getPrice() { return price; }
}


    


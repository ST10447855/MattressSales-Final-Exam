/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */


package mattresssales;

/**
 * @author dzivh
 */
public class ProductCalculationsTest {
    public static void main(String[] args) {
        System.out.println("--------------------------------------------------");
        System.out.println("      RUNNING UNIT TESTS FOR CALCULATIONS         ");
        System.out.println("--------------------------------------------------\n");

        double testPrice = 3500.00;
        lProductCalculations calc = new ProductCalculations("Joe Bloggs", "Cozy Nights Monarch mattress", testPrice);

        // Test 1: Validate GetVat() (Expected: 3500 * 0.15 = 525.0)
        double expectedVAT = 525.0;
        if (calc.GetVat() == expectedVAT) {
            System.out.println("[PASS] GetVat() Test: PASSED (Expected: " + expectedVAT + ", Got: " + calc.GetVat() + ")");
        } else {
            System.out.println("[FAIL] GetVat() Test: FAILED");
        }

        // Test 2: Validate GetCommission() (Expected: 3500 * 0.05 = 175.0)
        double expectedCommission = 175.0;
        if (calc.GetCommission() == expectedCommission) {
            System.out.println("[PASS] GetCommission() Test: PASSED (Expected: " + expectedCommission + ", Got: " + calc.GetCommission() + ")");
        } else {
            System.out.println("[FAIL] GetCommission() Test: FAILED");
        }

        // Test 3: Validate GetTotal() (Expected: 3500 + 525 + 175 = 4200.0)
        double expectedTotal = 4200.0;
        if (calc.GetTotal() == expectedTotal) {
            System.out.println("[PASS] GetTotal() Test: PASSED (Expected: " + expectedTotal + ", Got: " + calc.GetTotal() + ")");
        } else {
            System.out.println("[FAIL] GetTotal() Test: FAILED");
        }

        System.out.println("\n--------------------------------------------------");
        System.out.println("              ALL TESTS COMPLETED                 ");
        System.out.println("--------------------------------------------------");
    }
}
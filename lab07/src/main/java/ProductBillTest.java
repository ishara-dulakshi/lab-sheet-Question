/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ishar
 */
public class ProductBillTest {
  

    public static void main(String[] args) {

        ProductBill obj =
                new ProductBill("1500.00", "two");

        try {

            double total = obj.calculateTotal();
            System.out.println("Total = " + total);

        } catch (NumberFormatException e) {

            // Exception occurs because "two" cannot convert into a number
            System.out.println("Error: Price and quantity must be valid numbers.");

        } finally {

            System.out.println("Product bill calculation completed.");
        }

        System.out.println("Program continues...");
    }
}


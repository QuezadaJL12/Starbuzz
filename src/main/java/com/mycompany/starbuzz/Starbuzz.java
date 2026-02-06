/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.starbuzz;

/**
 *
 * @author Chino
 */
public class Starbuzz {

   private static void printReceipt(Beverage beverage) {
        System.out.printf("%-55s $%.2f%n", beverage.getDescription(), beverage.cost());
    }

    public static void main(String[] args) {

        //  Espresso solo
        Beverage order1 = new Espresso();
        printReceipt(order1);

        //  Dark Roast con Chocolate + Leche + Crema batida
        Beverage order2 = new DarkRoast();
        order2 = new Mocha(order2);
        order2 = new Milk(order2);
        order2 = new Whip(order2);
        printReceipt(order2);

        // Decaf con doble Chocolate y Crema batida
        Beverage order3 = new Decaf();
        order3 = new Mocha(order3);
        order3 = new Mocha(order3); // doble chocolate
        order3 = new Whip(order3);
        printReceipt(order3);
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.starbuzz;

/**
 *
 * @author Chino
 */
public abstract class Beverage {

    protected String description = "Bebida desconocida";

    public String getDescription() {
        return description;
    }

    public abstract double cost();
}

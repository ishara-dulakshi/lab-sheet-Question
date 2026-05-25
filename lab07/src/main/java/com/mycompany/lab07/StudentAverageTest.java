package com.mycompany.lab07;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ishar
 */
public class StudentAverageTest {
 

    public static void main(String[] args) {

        StudentAverageCalculator obj =
                new StudentAverageCalculator(500, 0);

        try {

            int average = obj.calculateAverage();
            System.out.println("Average = " + average);

        } catch (ArithmeticException e) {

            // Exception occurs because division by zero is not allowed
            System.out.println("Error: Number of students cannot be zero.");

        } finally {

            System.out.println("Average calculation completed.");
        }

        System.out.println("Program continues...");
    }

    
}

/*
 * UC2: Accept Robot Hazard Inputs
 *
 * Problem Statement:
 * Create a Java program to accept arm precision,
 * worker density and machinery state from the user
 * and display the entered values without validation.
 *
 * Sample Input:
 * 0.5
 * 10
 * Critical
 *
 * Sample Output:
 * Arm Precision: 0.5
 * Worker Density: 10
 * Machinery State: Critical
 */

import java.util.Scanner;

public class UC2_HazardAnalyzer {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Accept arm precision
        System.out.println("Enter Arm Precision (0.0 - 1.0):");
        double armPrecision = sc.nextDouble();

        // Accept worker density
        System.out.println("Enter Worker Density (1 - 20):");
        int workerDensity = sc.nextInt();

        // Consume the remaining newline
        sc.nextLine();

        // Accept machinery state
        System.out.println("Enter Machinery State (Worn/Faulty/Critical):");
        String machineryState = sc.nextLine();

        // Display the entered values
        System.out.println("Arm Precision: " + armPrecision);
        System.out.println("Worker Density: " + workerDensity);
        System.out.println("Machinery State: " + machineryState);

        sc.close();
    }
}

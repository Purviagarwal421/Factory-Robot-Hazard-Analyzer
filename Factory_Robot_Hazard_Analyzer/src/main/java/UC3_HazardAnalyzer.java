/*
 * UC3: Calculate Hazard Risk Score
 *
 * Problem Statement:
 * Accept arm precision, worker density and machinery
 * state and calculate the hazard risk score without
 * input validation.
 *
 * Formula:
 * Hazard Risk = ((1.0 - armPrecision) * 15.0)
 *               + (workerDensity * machineRiskFactor)
 *
 * Sample Input:
 * 0.5
 * 10
 * Critical
 *
 * Sample Output:
 * Robot Hazard Risk Score: 37.5
 */

import java.util.Scanner;

public class UC3_HazardAnalyzer {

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

        // Determine the machinery risk factor
        double machineRiskFactor;

        if (machineryState.equals("Worn")) {
            machineRiskFactor = 1.3;
        } else if (machineryState.equals("Faulty")) {
            machineRiskFactor = 2.0;
        } else {
            machineRiskFactor = 3.0;
        }

        // Calculate hazard risk score
        double hazardRisk =
                ((1.0 - armPrecision) * 15.0)
                + (workerDensity * machineRiskFactor);

        // Display the calculated score
        System.out.println("Robot Hazard Risk Score: " + hazardRisk);

        sc.close();
    }
}

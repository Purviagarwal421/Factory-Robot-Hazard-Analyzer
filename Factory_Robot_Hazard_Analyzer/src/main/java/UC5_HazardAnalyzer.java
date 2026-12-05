/*
 * UC5: Refactor Validation into a Separate Method
 *
 * Problem Statement:
 * Refactor the robot hazard analyzer by moving input
 * validation and hazard risk calculation into a separate
 * method to improve modularity and readability.
 *
 * Sample Input 1:
 * 0.5
 * 10
 * Critical
 *
 * Sample Output 1:
 * Robot Hazard Risk Score: 37.5
 *
 * Sample Input 2:
 * 1.3
 * 4
 * Worn
 *
 * Sample Output 2:
 * Error: Arm precision must be 0.0-1.0
 *
 * Sample Input 3:
 * 0.7
 * 26
 * Critical
 *
 * Sample Output 3:
 * Error: Worker density must be 1-20
 *
 * Sample Input 4:
 * 0.3
 * 14
 * Optimal
 *
 * Sample Output 4:
 * Error: Unsupported machinery state
 */

import java.util.Scanner;

public class UC5_HazardAnalyzer {

    // Validate inputs and calculate hazard risk
    public static double calculateHazardRisk(
            double armPrecision,
            int workerDensity,
            String machineryState) {

        // Validate arm precision
        if (!(armPrecision >= 0.0 && armPrecision <= 1.0)) {
            System.out.println("Error: Arm precision must be 0.0-1.0");
            return -1;
        }

        // Validate worker density
        if (workerDensity < 1 || workerDensity > 20) {
            System.out.println("Error: Worker density must be 1-20");
            return -1;
        }

        // Determine machinery risk factor
        double machineRiskFactor;

        if ("Worn".equals(machineryState)) {
            machineRiskFactor = 1.3;
        } else if ("Faulty".equals(machineryState)) {
            machineRiskFactor = 2.0;
        } else if ("Critical".equals(machineryState)) {
            machineRiskFactor = 3.0;
        } else {
            System.out.println("Error: Unsupported machinery state");
            return -1;
        }

        // Calculate and return hazard risk score
        return ((1.0 - armPrecision) * 15.0)
                + (workerDensity * machineRiskFactor);
    }

    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {

            // Accept arm precision
            System.out.println("Enter Arm Precision (0.0 - 1.0):");
            double armPrecision = sc.nextDouble();

            // Accept worker density
            System.out.println("Enter Worker Density (1 - 20):");
            int workerDensity = sc.nextInt();

            // Consume remaining newline
            sc.nextLine();

            // Accept machinery state
            System.out.println("Enter Machinery State (Worn/Faulty/Critical):");
            String machineryState = sc.nextLine();

            // Call the separate calculation method
            double hazardRisk = calculateHazardRisk(
                    armPrecision, workerDensity, machineryState);

            // Display score only when inputs are valid
            if (hazardRisk != -1) {
                System.out.println("Robot Hazard Risk Score: " + hazardRisk);
            }
        }
    }
}

/*
 * UC4: Validation Using Conditional Logic
 *
 * Problem Statement:
 * Validate arm precision, worker density and machinery
 * state using conditional statements before calculating
 * the robot hazard risk score.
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

public class UC4_HazardAnalyzer {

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

            // Validate arm precision
            if (!(armPrecision >= 0.0 && armPrecision <= 1.0)) {

                System.out.println("Error: Arm precision must be 0.0-1.0");

            // Validate worker density
            } else if (workerDensity < 1 || workerDensity > 20) {

                System.out.println("Error: Worker density must be 1-20");

            // Validate machinery state
            } else if (!machineryState.equals("Worn")
                    && !machineryState.equals("Faulty")
                    && !machineryState.equals("Critical")) {

                System.out.println("Error: Unsupported machinery state");

            } else {

                // Determine machinery risk factor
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

                // Display hazard risk score
                System.out.println("Robot Hazard Risk Score: " + hazardRisk);
            }
        }
    }
}

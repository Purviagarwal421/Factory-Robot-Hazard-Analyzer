/*
 * UC8: Fully Modular and OOPS-Compliant Hazard Analyzer
 *
 * Problem Statement:
 * Create a modular console application that accepts robot
 * hazard inputs, delegates validation and calculation to
 * RobotHazardAuditor and handles RobotSafetyException.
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

public class UC8_HazardAnalyzer {

    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {

            // Create the business logic object
            RobotHazardAuditor auditor = new RobotHazardAuditor();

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

            // Delegate calculation to RobotHazardAuditor
            double hazardRisk = auditor.calculateHazardRisk(
                    armPrecision, workerDensity, machineryState);

            // Display the calculated hazard risk score
            System.out.println("Robot Hazard Risk Score: " + hazardRisk);

        } catch (RobotSafetyException e) {

            // Display the custom exception message
            System.out.println(e.getMessage());
        }
    }
}

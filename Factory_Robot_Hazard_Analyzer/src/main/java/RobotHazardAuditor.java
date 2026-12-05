/*
 * UC8: Fully Modular and OOPS-Compliant Hazard Analyzer
 *
 * Problem Statement:
 * Create a dedicated business logic class to validate
 * robot hazard inputs, determine machinery risk factors
 * and calculate the hazard risk score.
 *
 * Formula:
 * Hazard Risk = ((1.0 - armPrecision) * 15.0)
 *               + (workerDensity * machineRiskFactor)
 *
 * Sample Input:
 * Arm Precision: 0.5
 * Worker Density: 10
 * Machinery State: Critical
 *
 * Sample Output:
 * Robot Hazard Risk Score: 37.5
 */

import java.util.Map;

public class RobotHazardAuditor {

    // Store machinery states and corresponding risk factors
    private static final Map<String, Double> RISK_FACTORS =
            Map.of(
                    "Worn", 1.3,
                    "Faulty", 2.0,
                    "Critical", 3.0
            );

    // Validate inputs and calculate hazard risk score
    public double calculateHazardRisk(
            double armPrecision,
            int workerDensity,
            String machineryState)
            throws RobotSafetyException {

        // Validate arm precision and worker density
        validateArmPrecision(armPrecision);
        validateWorkerDensity(workerDensity);

        // Retrieve the machinery risk factor
        double machineRiskFactor =
                getMachineRiskFactor(machineryState);

        // Calculate and return the hazard risk score
        return ((1.0 - armPrecision) * 15.0)
                + (workerDensity * machineRiskFactor);
    }

    // Validate arm precision range
    private void validateArmPrecision(double armPrecision)
            throws RobotSafetyException {

        if (!(armPrecision >= 0.0 && armPrecision <= 1.0)) {

            throw new RobotSafetyException(
                    "Error: Arm precision must be 0.0-1.0");
        }
    }

    // Validate worker density range
    private void validateWorkerDensity(int workerDensity)
            throws RobotSafetyException {

        if (workerDensity < 1 || workerDensity > 20) {

            throw new RobotSafetyException(
                    "Error: Worker density must be 1-20");
        }
    }

    // Validate machinery state and return its risk factor
    private double getMachineRiskFactor(String machineryState)
            throws RobotSafetyException {

        if (machineryState == null
                || !RISK_FACTORS.containsKey(machineryState)) {

            throw new RobotSafetyException(
                    "Error: Unsupported machinery state");
        }

        return RISK_FACTORS.get(machineryState);
    }
}

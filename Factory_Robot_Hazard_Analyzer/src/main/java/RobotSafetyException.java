/*
 * UC6: Custom Exception
 *
 * Problem Statement:
 * Create a user-defined checked exception to handle
 * invalid robot hazard inputs.
 *
 * Sample Usage:
 * throw new RobotSafetyException(
 *     "Error: Arm precision must be 0.0-1.0");
 *
 * Sample Output:
 * Error: Arm precision must be 0.0-1.0
 */

public class RobotSafetyException extends Exception {

    // Pass the error message to the parent Exception class
    public RobotSafetyException(String message) {
        super(message);
    }
}

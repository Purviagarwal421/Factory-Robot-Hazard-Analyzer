# Factory Robot Hazard Analyzer

## Project Overview

The Factory Robot Hazard Analyzer is a Java-based application
developed as part of the BridgeLabz Java Training Program.

The application evaluates the hazard risk score of a factory
robot based on arm precision, worker density and machinery state.

It demonstrates a use-case-driven development approach,
Object-Oriented Programming, input validation, exception
handling and modular software design.

## Hazard Risk Calculation

Hazard Risk = ((1.0 - armPrecision) * 15.0)
              + (workerDensity * machineRiskFactor)

### Machinery Risk Factors

| Machinery State | Risk Factor |
| --- | --- |
| Worn | 1.3 |
| Faulty | 2.0 |
| Critical | 3.0 |

### Input Validation

- Arm precision must be between 0.0 and 1.0.
- Worker density must be between 1 and 20.
- Machinery state must be Worn, Faulty or Critical.
- Machinery state is case-sensitive.
- Invalid values are handled using RobotSafetyException.

## Repository Branches

| Branch | Description |
| --- | --- |
| `main` | Project documentation |
| `develop` | Complete integrated application |
| `feature/uc1-display-static-hazard-message` | Display application name |
| `feature/uc2-accept-robot-hazard-inputs` | Accept robot hazard inputs |
| `feature/uc3-calculate-hazard-risk-score` | Calculate hazard risk |
| `feature/uc4-validation-using-conditional-logic` | Validate input values |
| `feature/uc5-refactor-validation` | Refactor validation into a method |
| `feature/uc6-custom-exception` | Implement custom exception handling |
| `feature/uc7-machinery-state-risk-mapping` | Map machinery states to risk factors |
| `feature/uc8-modular-oops-hazard-analyzer` | Fully modular OOPS application |

## Use Cases Implemented

### UC1: Display Static Hazard Message

- Created FactoryRobotHazardAnalyzer.java.
- Displayed the application name using a print statement.
- Demonstrated the Java program entry point.

### UC2: Accept Robot Hazard Inputs

- Created UC2_HazardAnalyzer.java.
- Accepted arm precision, worker density and machinery state.
- Used Scanner for console input.
- Displayed the entered values.

### UC3: Calculate Hazard Risk Score

- Created UC3_HazardAnalyzer.java.
- Implemented the specified hazard risk formula.
- Calculated risk assuming valid inputs.

### UC4: Validation Using Conditional Logic

- Created UC4_HazardAnalyzer.java.
- Validated arm precision and worker density ranges.
- Validated supported machinery states.
- Displayed appropriate error messages using if-else.

### UC5: Refactor Validation

- Created UC5_HazardAnalyzer.java.
- Introduced calculateHazardRisk() method.
- Separated validation and calculation from main().
- Improved readability and modularity.

### UC6: Introduce Custom Exception

- Created RobotSafetyException.java.
- Created UC6_HazardAnalyzer.java.
- Implemented a user-defined checked exception.
- Used throw, throws and try-catch.
- Displayed error messages using getMessage().

### UC7: Machinery State Risk Mapping

- Created UC7_HazardAnalyzer.java.
- Implemented risk mapping using Map.
- Supported case-sensitive machinery states.
- Handled unsupported states using RobotSafetyException.

### UC8: Fully Modular OOPS Hazard Analyzer

- Created RobotHazardAuditor.java.
- Created UC8_HazardAnalyzer.java.
- Separated business logic from console interaction.
- Reused the custom exception class.
- Applied encapsulation, abstraction and modularity.
- Followed the Single Responsibility Principle.

## Project Structure

The complete source code is available on the develop branch.

```text
Factory-Robot-Hazard-Analyzer/
├── .gitignore
└── Factory_Robot_Hazard_Analyzer/
    └── src/
        └── main/
            └── java/
                ├── FactoryRobotHazardAnalyzer.java
                ├── UC2_HazardAnalyzer.java
                ├── UC3_HazardAnalyzer.java
                ├── UC4_HazardAnalyzer.java
                ├── UC5_HazardAnalyzer.java
                ├── UC6_HazardAnalyzer.java
                ├── UC7_HazardAnalyzer.java
                ├── UC8_HazardAnalyzer.java
                ├── RobotSafetyException.java
                └── RobotHazardAuditor.java
```

## Technologies Used

- Java
- IntelliJ IDEA
- Java Collections Framework
- Git
- GitHub

## Concepts Applied

- Classes and Objects
- Primitive Data Types
- Conditional Statements
- Methods and Return Values
- Scanner
- Encapsulation
- Abstraction
- Inheritance
- Custom Checked Exceptions
- Exception Handling
- Throw and Throws
- Try-Catch
- Try-with-Resources
- Map and Immutable Collections
- Single Responsibility Principle
- Separation of Concerns
- Modular Programming

## Sample Input and Output

### Test Case 1: Valid Inputs

```text
Enter Arm Precision (0.0 - 1.0):
0.5
Enter Worker Density (1 - 20):
10
Enter Machinery State (Worn/Faulty/Critical):
Critical
Robot Hazard Risk Score: 37.5
```

### Test Case 2: Invalid Arm Precision

```text
Enter Arm Precision (0.0 - 1.0):
1.3
Enter Worker Density (1 - 20):
4
Enter Machinery State (Worn/Faulty/Critical):
Worn
Error: Arm precision must be 0.0-1.0
```

### Test Case 3: Invalid Worker Density

```text
Enter Arm Precision (0.0 - 1.0):
0.7
Enter Worker Density (1 - 20):
26
Enter Machinery State (Worn/Faulty/Critical):
Critical
Error: Worker density must be 1-20
```

### Test Case 4: Unsupported Machinery State

```text
Enter Arm Precision (0.0 - 1.0):
0.3
Enter Worker Density (1 - 20):
14
Enter Machinery State (Worn/Faulty/Critical):
Optimal
Error: Unsupported machinery state
```

## How to Run

1. Clone the repository.
2. Switch to the develop branch.
3. Open the project in IntelliJ IDEA.
4. Mark Factory_Robot_Hazard_Analyzer/src/main/java
   as the Sources Root.
5. Run UC8_HazardAnalyzer.java.
6. Enter the required robot hazard inputs.

## Learning Outcomes

- Understood use-case-driven software development.
- Implemented business logic using Java.
- Practiced input validation and defensive programming.
- Developed custom checked exceptions.
- Applied Object-Oriented Programming principles.
- Implemented structured risk mapping using Map.
- Improved maintainability through modular design.
- Practiced Git branching, merging and version control.

## Author

Purvi Agarwal

BridgeLabz Java Training Program

# Grade Management System

## Project Overview
The Grade Management System is a Java-based console application developed as part of an internship project.  
It allows users to store and manage student marks, calculate averages, assign grades, and generate performance reports.

The project follows a modular design using Java packages and demonstrates the use of arrays, ArrayList, control structures, and object-oriented programming concepts.


## Objectives
- Store student names and marks for multiple subjects
- Calculate average, highest, and lowest marks
- Assign grade categories (A, B, C, D, F)
- Generate performance summary reports
- Implement input validation for marks (0–100)
- Provide an interactive menu-driven interface


##  Technologies Used
- Java
- VS Code
- Command Line / Terminal
- Git & GitHub


## Project Structure
GradeManagementSystem/
│
├── src/
│ └── grademanagement/
│ ├── GradeManagementSystem.java
│ ├── StudentGrade.java
│ ├── GradeCalculator.java
│ ├── ReportGenerator.java
│
├── docs/
│ ├── Project_Description.md
│ └── Class_Diagram.txt
│
├── sample_data/
│ └── sample_students.txt
│
└── README.md 


##  How to Run the Project

Step 1: Open Terminal in Project Root
cd GradeManagementSystem

Step 2: Compile the Source Files
javac src/grademanagement/*.java

Step 3: Run the Application
java -cp src grademanagement.GradeManagementSystem
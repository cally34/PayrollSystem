/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.payroll;

/**
 *
 * @author Cally
 */
import java.util.Scanner;



public class EmployeePayrollSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        
        Employee employee1 = new Employee("John Darrell Hicban", "Administrative Assistant", 18000);
        Employee employee2 = new Employee("Clarice Mejia", "Marketing Officer", 25000);
        Employee employee3 = new Employee("Matthew Karl Vitug", "IT Support Technician", 30000);

        System.out.println("Select 1 or 2:");
        System.out.println("[1] Employees");
        System.out.println("[2] Stop the program");
        int choice = scanner.nextInt();

        if (choice != 1) {
            System.out.println(choice == 2 ? "The program has stopped." : "INVALID INPUT!");
            return;
        }

        
        while (true) {
            System.out.println("\nSelect an Employee: ");
            System.out.println("[1] John Darrell Hicban");
            System.out.println("[2] Clarice Mejia");
            System.out.println("[3] Matthew Karl Vitug");
            System.out.println("[4] Exit");

            int employeeChoice = scanner.nextInt();
            Employee selectedEmployee = null;

            switch (employeeChoice) {
                case 1 -> selectedEmployee = employee1;
                case 2 -> selectedEmployee = employee2;
                case 3 -> selectedEmployee = employee3;
                case 4 -> {
                    System.out.println("Exiting program...");
                    return;
                }
                default -> {
                    System.out.println("Invalid employee selection.");
                    continue;
                }
            }

            
            while (true) {
                selectedEmployee.displayDetails();
                System.out.println("\n[1] Add Bonus");
                System.out.println("[2] Go Back to Employee List");

                int action = scanner.nextInt();

                switch (action) {
                    case 1 -> {
                        System.out.print("Enter Bonus: ");
                        double bonus = scanner.nextDouble();
                        selectedEmployee.applyBonus(bonus);
                        System.out.printf("Bonus Added: Php %,.2f%n", selectedEmployee.calculateMonthlyPay());
                    }
                    case 2 -> {
                        System.out.println("Going back to Employee List...");
                        break;
                    }
                    default -> System.out.println("Invalid option.");
                }

                if (action == 2) break; 
            }
        }
    }
}
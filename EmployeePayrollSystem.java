/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.employeepayrollsystem;

/**
 *
 * @author gmlol
 */
import java.util.Scanner;

public class EmployeePayrollSystem {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Persistent bonus variables for each employee
        double bonusJohn = 0;
        double bonusClarice = 0;
        double bonusMatthew = 0;

        System.out.println("Select 1 or 2:");
        System.out.println("[1] Employee's");
        System.out.println("[2] Stop the program");
        int choice = scanner.nextInt();

        if (choice == 1) {
            System.out.println("");

            while (true) {
                System.out.println("Select an Employee: ");
                System.out.println("[1] John Darrell Hicban");
                System.out.println("[2] Clarice Mejia");
                System.out.println("[3] Matthew Karl Vitug");
                System.out.println("[4] Exit");

                int employees = scanner.nextInt();

                switch (employees) {
                    case 1:
                        while (true) {
                            System.out.println("\nName: John Darrell Hicban");
                            System.out.println("Position: Administrative Assistant");
                            System.out.println("Base Salary: PHP 18,000");
                            System.out.printf("Total Salary (With Bonus): Php %,.2f%n", 18000 + bonusJohn);

                            System.out.println("\nType [1] to add a bonus - Type [2] to go back: ");
                            int addBonus1 = scanner.nextInt();

                            switch (addBonus1) {
                                case 1:
                                    System.out.print("Enter Bonus: ");
                                    bonusJohn += scanner.nextDouble();
                                    System.out.printf("Bonus Added To John Darrell Hicban: Php %,.2f%n", 18000 + bonusJohn);
                                    break;
                                case 2:
                                    System.out.println("Going Back to Employee Profile");
                                    break;
                                default:
                                    System.out.println("Invalid option.");
                            }

                            if (addBonus1 == 2) break;
                        }
                        break;

                    case 2:
                        while (true) {
                            System.out.println("\nName: Clarice Mejia");
                            System.out.println("Position: Marketing Officer");
                            System.out.println("Base Salary: PHP 25,000");
                            System.out.printf("Total Salary (With Bonus): Php %,.2f%n", 25000 + bonusClarice);

                            System.out.println("\nType [1] to add a bonus - Type [2] to go back: ");
                            int addBonus2 = scanner.nextInt();

                            switch (addBonus2) {
                                case 1:
                                    System.out.print("Enter Bonus: ");
                                    bonusClarice += scanner.nextDouble();
                                    System.out.printf("Total Salary: Php %,.2f%n", 25000 + bonusClarice);
                                    break;
                                case 2:
                                    System.out.println("Going Back to Employee Profile");
                                    break;
                                default:
                                    System.out.println("Invalid option.");
                            }

                            if (addBonus2 == 2) break;
                        }
                        break;

                    case 3:
                        while (true) {
                            System.out.println("\nName: Matthew Karl Vitug");
                            System.out.println("Position: IT Support Technician");
                            System.out.println("Base Salary: PHP 30,000");
                            System.out.printf("Total Salary (With Bonus): Php %,.2f%n", 30000 + bonusMatthew);

                            System.out.println("\nType [1] to add a bonus - Type [2] to go back: ");
                            int addBonus3 = scanner.nextInt();

                            switch (addBonus3) {
                                case 1:
                                    System.out.print("Enter Bonus: ");
                                    bonusMatthew += scanner.nextDouble();
                                    System.out.printf("Total Salary: Php %,.2f%n", 30000 + bonusMatthew);
                                    break;
                                case 2:
                                    System.out.println("Going Back to Employee Profile");
                                    break;
                                default:
                                    System.out.println("Invalid option.");
                            }

                            if (addBonus3 == 2) break;
                        }
                        break;

                    case 4:
                        System.out.println("Exiting program...");
                        return;

                    default:
                        System.out.println("Invalid employee selection.");
                }
            }

        } else if (choice == 2) {
            System.out.println("The Program has stopped.");
        } else {
            System.out.println("INVALID INPUT!");
        }
    }
}

 
        


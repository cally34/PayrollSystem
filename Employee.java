/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.payroll;

/**
 *
 * @author Cally
 */
public class Employee {
    String name;
    String position;
    double salary;
    double monthlySalary;
    double bonus; 

    
    public Employee(String name, String position, double salary) {
        this.name = name;
        this.position = position;
        this.salary = salary;
        this.monthlySalary = monthlySalary;
        this.bonus = 0;
    }

    
    public void displayDetails() {
        System.out.println("\nName: " + name);
        System.out.println("Position: " + position);
        System.out.printf("Monthly Salary: Php %,.2f%n", salary);
        System.out.printf("Total Salary (With Bonus): Php %,.2f%n", salary + bonus);
        
    }

    
    public double calculateMonthlyPay() {
        return salary + bonus;
    }

    
    public void applyBonus(double bonusAmount) {
        bonus += bonusAmount;
    }
}


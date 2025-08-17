package com.frontend;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

import com.controller.EmployeeController;
import com.entity.Employee;

public class EmployeeOperations {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Employee emp = new Employee();

        System.out.print("Enter Employee First Name: ");
        emp.setFirstName(sc.next());

        System.out.print("Enter Employee Last Name: ");
        emp.setLastName(sc.next());

        sc.nextLine(); 
        System.out.print("Enter Employee Birth-Date (yyyy-MM-dd): ");
        String dateInput = sc.nextLine().trim();
        LocalDate birthDate = LocalDate.parse(dateInput, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        emp.setBirthDate(birthDate);

        System.out.print("Enter Employee Email: ");
        emp.setEmail(sc.next());

        System.out.print("Enter Employee Salary: ");
        emp.setSalary(sc.nextDouble());

        sc.nextLine(); 
        System.out.print("Enter Employee Department: ");
        emp.setDepartment(sc.nextLine());

        EmployeeController controller = new EmployeeController();
        controller.addEmployee(emp);
        
        System.out.println("✅ Employee added successfully!");
        sc.close(); 
        
 
    }
}

package com.frontend;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

import com.controller.EmployeeController;
import com.entity.Employee;

public class UpdateEmployee {
	public static void main(String[] args) {
		Employee emp = new Employee();
		Scanner sc = new Scanner(System.in);
		
		    System.out.print("Enter the ID , Which You Want to Update the details : ");
		    int id = sc.nextInt();
		    sc.nextLine();
		
		    System.out.println("Enter First Name: ");
	        String firstName = sc.nextLine();

	        System.out.println("Enter  Last Name: ");
	        String lastName = sc.nextLine();

	        System.out.println("Enter New Email: ");
	        String email = sc.nextLine();

	        System.out.println("Enter New Department: ");
	        String department = sc.nextLine();

	        System.out.println("Enter New Salary: ");
	        double salary = sc.nextDouble();
        
        EmployeeController controller = new EmployeeController();
        controller.updateEmployee(id,firstName,lastName,email,department,salary);
		
	}

}

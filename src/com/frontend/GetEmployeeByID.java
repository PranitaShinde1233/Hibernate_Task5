package com.frontend;

import java.util.Scanner;

import com.controller.EmployeeController;
import com.entity.Employee;

public class GetEmployeeByID {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Employee emp = new Employee();
		
		System.out.print("Enter the ID that You want to Retrive : ");
		int id = sc.nextInt();
		
		EmployeeController controller = new EmployeeController();
		controller.getEmployeeByID(id);
		
		
		
		
	}

}

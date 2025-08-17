package com.controller;

import com.dao.EmployeeDao;
import com.entity.Employee;
import com.service.EmployeeService;

public class EmployeeController {

	public void addEmployee(Employee emp) {
		EmployeeService service = new EmployeeService();
		String empMsg = service.addEmployee(emp);
		System.out.println(empMsg);
		
	}

	public void getAllEmployeeList() {
		EmployeeService service = new EmployeeService();
		service.getAllEmployeeList();
		
	}

	public void getEmployeeByID(int id) {
		EmployeeService service = new EmployeeService();
		service.getEmployeeByID(id);
	}

	public void updateEmployee(int id, String firstName, String lastName, String email, String department,
			double salary) {
		EmployeeService service = new EmployeeService();
		service.updateEmployee( id,firstName,lastName, email,department,salary);
		
	}

	public void deleteEmployee(int id) {
		EmployeeService service = new EmployeeService();
		service.deleteEmployee(id);
	}



}

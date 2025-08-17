package com.service;

import com.dao.EmployeeDao;
import com.entity.Employee;

public class EmployeeService {

	public String addEmployee(Employee emp) {
		EmployeeDao dao = new EmployeeDao();
		boolean employee = dao.addEmployee(emp);
		
		if(employee) {
			return "Employee Added In the Database Successfully..........!!!!";
			
		}
		else {
			return "Employee Added to Fail in the Database.............!!!!!!";
		}
		
	}

	public void getAllEmployeeList() {
		EmployeeDao dao = new EmployeeDao();
		dao.getAllEmployeeList();
		
	}

	public void getEmployeeByID(int id) {
		EmployeeDao dao = new EmployeeDao();
		dao.getEmployeeByID(id);
		
	}

	public void updateEmployee(int id, String firstName, String lastName, String email, String department,
			double salary) {
		EmployeeDao dao = new EmployeeDao();
		dao.updateEmployee( id,firstName,lastName, email,department,salary);;
		
	}

	public void deleteEmployee(int id) {
		EmployeeDao dao = new EmployeeDao();
		dao.deleteEmployee(id);
		
	}

}

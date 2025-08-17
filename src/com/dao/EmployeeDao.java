package com.dao;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Scanner;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;

import com.entity.Employee;

import hibernate_config.HibernateConfiguration;

public class EmployeeDao {
	Scanner sc = new Scanner(System.in);

	public boolean addEmployee(Employee emp) {
		SessionFactory factory = HibernateConfiguration.getSessionFactory();
		Session session = factory.openSession();
		session.save(emp);
		session.beginTransaction().commit();
		return true;
	}


	public void getAllEmployeeList() {
		SessionFactory factory = HibernateConfiguration.getSessionFactory();
		Session session = factory.openSession();
		
		Criteria criteria = session.createCriteria(Employee.class);
		List<Employee> list = criteria.list();
		System.out.println("This is a list of all the Employeees in the Organization");
		for (Employee employee : list) {
			System.out.println(employee);
		}
		
	}


	public void getEmployeeByID(int id) {
		SessionFactory factory = HibernateConfiguration.getSessionFactory();
		Session session = factory.openSession();
		
		Employee employee = session.get(Employee.class, id);
		System.out.println(employee);
	}



	public void updateEmployee(int id, String firstName, String lastName, String email, String department,
			double salary) {
		SessionFactory factory = HibernateConfiguration.getSessionFactory();
		Session session = factory.openSession();
		 Employee emp = session.get(Employee.class, id);
	        if (emp != null) {
	            emp.setFirstName(firstName);
	            emp.setLastName(lastName);
	            emp.setEmail(email);
	            emp.setDepartment(department);
	            emp.setSalary(salary);
	            emp.setDateOfModification(LocalDateTime.now());

	            session.update(emp);
	            session.beginTransaction().commit();
	            System.out.println("✅ Employee updated successfully.");
	        } else {
	            System.out.println("❌ Employee with ID " + id + " not found.");
	        }

	        session.close();
	    }


	public void deleteEmployee(int id) {
		SessionFactory factory = HibernateConfiguration.getSessionFactory();
		Session session = factory.openSession();
		Employee emp = session.get(Employee.class,id);
		
		if(emp != null) {
		    session.delete(emp);
		    session.beginTransaction().commit();
		    System.out.println("Employee Deleted Sucssesfully..........!!!!!!!!!!!!");
		}
		else {
			 System.out.println("❌ Employee with ID " + id + " not found.");
		}
		session.close();
		
}	
	}

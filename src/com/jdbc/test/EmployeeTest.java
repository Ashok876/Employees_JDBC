package com.jdbc.test;
import java.util.List;
import java.util.Scanner;
import com.jdbc.dao.EmployeeDaoImp;
import com.jdbc.dta.Employee;
public class EmployeeTest {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);	
		EmployeeDaoImp emp = new EmployeeDaoImp();
		
//		1. Get All Employees
		List<Employee> e = emp.getEmployee();
		for(Employee em : e) {
			System.out.println(em);
		}
		
//		2.Get Employee By Id
		System.out.println("Enter the EmployeeId");
		int employeeId = sc.nextInt();
		Employee employee =emp.getEmployee(employeeId);
		System.out.println(employee);
		
//		3.Insert Employee
		System.out.println("Enter Details");
		int id = sc.nextInt();
		String name = sc.next();
		String designation = sc.next();
		int salary = sc.nextInt();
		boolean employees = emp.insertEmployee(id, name, designation, salary);
		System.out.print(employees);
		
//      4.Update Salary
		System.out.println("Enter the salary update");
		int n = sc.nextInt();
		int newSalary = sc.nextInt();
		Employee e1 =emp.getEmployee(n);
		e1.setSalary(newSalary);
		System.out.println(emp.updateEmployee(e1));
		
//		5.Delete Employee By Id
		System.out.println("enter the delete Id");
		int n1 = sc.nextInt();
		System.out.println(emp.deleteEmployee(n1));
      }
}

package com.jdbc.dao;

import java.util.List;

import com.jdbc.dta.Employee;

public interface EmployeeDao {
	
	public List<Employee> getEmployee();
	
	public Employee getEmployee(int id);
	
	public boolean insertEmployee(int id, String name, String designation, int salary);

	public boolean updateEmployee(Employee e);
	
	public boolean deleteEmployee(int id);
	

}

package com.jdbc.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import com.jdbc.connector.ConnectorFactory;
import com.jdbc.dta.Employee;

public class EmployeeDaoImp implements EmployeeDao {

	public List<Employee> getEmployee() {
		ArrayList<Employee> emp = new ArrayList<>();
		try(Connection con = ConnectorFactory.requestConnector()) {
			String query = "select * from emp";
			Statement st = con.createStatement();
			ResultSet res = st.executeQuery(query);
			while(res.next()) {
				int id = res.getInt(1);
				String name = res.getString(2);
				String designation = res.getString(3);
				int salary = res.getInt(4);
				Employee e = new Employee(id,name,designation,salary);		
				emp.add(e);	
			}
		}catch (Exception e) {
			e.printStackTrace();
		}
		return emp;
	}

	public Employee getEmployee(int id) {
		Employee emp = null;
		try(Connection con = ConnectorFactory.requestConnector()) {
			String query = "select * from emp where id = ?";
			PreparedStatement pst = con.prepareStatement(query);
			pst.setInt(1, id);
		    ResultSet res = pst.executeQuery();
		    res.next();
		    emp = new Employee(res.getInt(1),res.getString(2),res.getString(3),res.getInt(4));
		}catch (Exception e1) {
			e1.printStackTrace();
		}
		
		return emp;
	}

	public boolean insertEmployee(int id, String name, String designation, int salary) {
		int i =0;
		try(Connection con = ConnectorFactory.requestConnector()) {
			String query = "insert into emp (`id`,`name`,`designation`,`salary`) values (?,?,?,?)";
			PreparedStatement pst = con.prepareStatement(query);
			pst.setInt(1, id);
			pst.setString(2, name);
			pst.setString(3, designation);
			pst.setInt(4, salary);
			i = pst.executeUpdate();
		}catch (Exception e2) {
			e2.printStackTrace();
		}
		return (i>0)? true : false ;
	}

	public boolean updateEmployee(Employee e) {
		int n=0;
		try (Connection con = ConnectorFactory.requestConnector()){
			String query = "update emp set salary = ? where id = ?";
			PreparedStatement pst = con.prepareStatement(query);
			pst.setInt(1, e.getSalary());
			pst.setInt(2, e.getId());
			n = pst.executeUpdate();	
		}catch(Exception e3) {
			e3.printStackTrace();
		}
		boolean b = (n==1) ? true:  false;
		return b;
	}

	public boolean deleteEmployee(int id) {
		  int n=0;
	      try (Connection con = ConnectorFactory.requestConnector()){
	    	  	  String query = "delete from emp where id = ?";
	    	  	  PreparedStatement pst = con.prepareStatement(query);
	    	  	  pst.setInt(1, id);
	    	  	  n = pst.executeUpdate();
	      }catch (Exception e4) {
	    	  	e4.printStackTrace();
	      }
	      boolean b = (n==1) ? true:  false;
		  return b;
	}

}

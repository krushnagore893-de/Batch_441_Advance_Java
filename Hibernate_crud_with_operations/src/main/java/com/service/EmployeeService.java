package com.service;

import com.dao.EmployeeDao;

import com.entity.Employee;

public class EmployeeService {

	public String insertData(Employee e) {
		EmployeeDao dao = new EmployeeDao();
		return dao.InsertData(e);
	}
	
	public Employee getData(int id) {
		EmployeeDao dao = new EmployeeDao();
		return dao.GetData(id);
	}
	
	
	
	public String deleteData(int id) {
		EmployeeDao dao = new EmployeeDao();
		return dao.deleteData(id);
	}
	
	
	public String updateData(Employee e) {
		EmployeeDao dao = new EmployeeDao();

		return dao.UpdateData(e);
	}
	
	

}
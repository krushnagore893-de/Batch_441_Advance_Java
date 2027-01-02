
package com.dao;

import java.lang.ModuleLayer.Controller;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.MutationQuery;
import org.hibernate.query.Query;

import com.entity.Employee;

public class EmployeeDao {

	// INSERT


public String insertEmployee(Employee emp) {

	Configuration cfg = new Configuration();
	cfg.configure("hibernate.cfg.xml");
	cfg.addAnnotatedClass(Employee.class);

	SessionFactory sf = cfg.buildSessionFactory();
	Session ss = sf.openSession();
	Transaction tr = ss.beginTransaction();
	String hqlQuery = "insert into empData(empId,city,exp,name) "
	                + "values(:empId,:city,:exp,:name)";

	MutationQuery query = ss.createNativeMutationQuery(hqlQuery);

	query.setParameter("empId", emp.getEmpId());
	query.setParameter("city", emp.getCity());
	query.setParameter("exp", emp.getExp());
	query.setParameter("name", emp.getName());
	query.executeUpdate();
	System.out.println("Inserted ... !");

	tr.commit();
	ss.close();
	sf.close();

	return "Inserted Successfully";
	
}

	// FETCH ALL
	public List<Employee> fetchAllEmployee() {

		Configuration cfg = new Configuration();
		cfg.configure();
		cfg.addAnnotatedClass(Employee.class);

		SessionFactory sf = cfg.buildSessionFactory();
		Session ss = sf.openSession();
		Transaction tr = ss.beginTransaction();

		String hqlQuery = "from Employee";
		Query<Employee> query = ss.createQuery(hqlQuery, Employee.class);

		List<Employee> list = query.getResultList();
		System.out.println(list);

		tr.commit();
		ss.close();

		return list;
	}

	// UPDATE
	public String updateEmployee(int id, String name) {

		Configuration cfg = new Configuration();
		cfg.configure();
		cfg.addAnnotatedClass(Employee.class);

		SessionFactory sf = cfg.buildSessionFactory();
		Session ss = sf.openSession();
		Transaction tr = ss.beginTransaction();

		String hqlQuery = "update Employee set name =: name where id =: id";

		MutationQuery query = ss.createMutationQuery(hqlQuery);
		query.setParameter("name", name);
		query.setParameter("id", id);
		query.executeUpdate();

		tr.commit();
		ss.close();
		System.out.println("Updated....!");

		return "Updated Successfully";
	}

	// DELETE
	public String deleteEmployee(int id) {

		Configuration cfg = new Configuration();
		cfg.configure();
		cfg.addAnnotatedClass(Employee.class);

		SessionFactory sf = cfg.buildSessionFactory();
		Session ss = sf.openSession();
		Transaction tr = ss.beginTransaction();

		String hqlQuery = "delete from Employee where id =: id";
		MutationQuery query = ss.createMutationQuery(hqlQuery);
		query.setParameter("id", id);
		query.executeUpdate();
		System.out.println("delete ...!");

		tr.commit();
		ss.close();
		return "Deleted Successfully";
	}
}

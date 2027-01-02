
package com.service;

import java.util.List;

import com.dao.EmployeeDao;
import com.entity.Employee;

public class EmployeeService {

    EmployeeDao dao = new EmployeeDao();

    // INSERT
    public String insertEmployee(Employee emp) {
        String msg = dao.insertEmployee(emp);
        return msg;
    }

    // FETCH ALL
    public List<Employee> fetchAllEmployee() {
        List<Employee> list = dao.fetchAllEmployee();
        return list;
    }

    // UPDATE
    public String updateEmployee(int id, String name) {
        String msg = dao.updateEmployee(id, name);
        return msg;
    }

    // DELETE
    public String deleteEmployee(int id) {
        String msg = dao.deleteEmployee(id);
        return msg;
    }
}

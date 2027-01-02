
package com.controller;

import java.util.List;
import java.util.Scanner;

import com.entity.Employee;
import com.service.EmployeeService;

public class EmployeeController {

    public static void main(String[] args) {

        EmployeeService service = new EmployeeService();

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== EMPLOYEE MANAGEMENT SYSTEM =====");
            System.out.println("1. Insert Employee");
            System.out.println("2. Fetch All Employee");
            System.out.println("3. Update Employee");
            System.out.println("4. Delete Employee");
            System.out.println("5. Exit");

            System.out.print("Enter Your Choice: ");
            int choice = sc.nextInt();

            switch (choice) {

            // INSERT
            case 1:

                System.out.print("Enter Employee ID: ");
                int id = sc.nextInt();

                sc.nextLine();

                System.out.print("Enter Employee Name: ");
                String name = sc.nextLine();

                System.out.print("Enter Employee City: ");
                String city = sc.nextLine();

                System.out.print("Enter Employee Experience: ");
                int exp = sc.nextInt();

                Employee emp = new Employee(id, name, city, exp);

                String insertMsg = service.insertEmployee(emp);

                System.out.println(insertMsg);

                break;

            // FETCH ALL
            case 2:

                List<Employee> list = service.fetchAllEmployee();

                System.out.println("Employee Details:");

                for (Employee e : list) {
                    System.out.println(e);
                }

                break;

            // UPDATE
            case 3:

                System.out.print("Enter Employee ID: ");
                int updateId = sc.nextInt();

                sc.nextLine();

                System.out.print("Enter New Name: ");
                String newName = sc.nextLine();

                String updateMsg =
                        service.updateEmployee(updateId, newName);

                System.out.println(updateMsg);

                break;

            // DELETE
            case 4:

                System.out.print("Enter Employee ID: ");
                int deleteId = sc.nextInt();

                String deleteMsg =
                        service.deleteEmployee(deleteId);

                System.out.println(deleteMsg);

                break;

            // EXIT
            case 5:

                System.out.println("Thank You!");

                sc.close();

                return;

            default:

                System.out.println("Invalid Choice");
            }
        }
    }
}

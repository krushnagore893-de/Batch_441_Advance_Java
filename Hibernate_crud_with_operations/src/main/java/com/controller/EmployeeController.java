
package com.controller;

import java.util.Scanner;

import com.entity.Employee;
import com.service.EmployeeService;

public class EmployeeController {

    public static void main(String[] args) {

        EmployeeService es = new EmployeeService();

        
        Scanner sc = new Scanner(System.in);

        System.out.println("===== EMPLOYEE MANAGEMENT SYSTEM =====");
        System.out.println("1. Insert Employee");
        System.out.println("2. get Employee");
        System.out.println("3. Update Employee");
        
        System.out.println("4. Delete Employee");
        System.out.println("Enter your choice:");
        
        int choice = sc.nextInt();
        
        switch(choice) {
        
        case 1 : 
        
        	System.out.println("Enter your id:");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.println("Enter your name:");
            String name = sc.nextLine();

            System.out.println("Enter your city:");
            String city = sc.nextLine();

            System.out.println("Enter your exp:");
            int exp = sc.nextInt();
            
            Employee e = new Employee(id, name, city, exp);
            
            String insertResult = es.insertData(e);
            
            System.out.println(insertResult);
            
            break;
                  
        case 2:

            System.out.print("Enter employee id :");
            int id1 = sc.nextInt();

            Employee emp = es.getData(id1);

            if (emp != null) {
                System.out.println(emp);
            } else {
                System.out.println("Employee Not Found!");
            }

            break;
            
        case 3 :
        	System.out.print("Enter employee id to update :");
        	int updateId = sc.nextInt();
        	sc.nextLine();
        	
        	System.out.print("Enter your name :");
        	String newName = sc.nextLine();
        	
        	System.out.print("Enter new city :");
        	String newCity = sc.nextLine();
        	
        	
        	System.out.print("Enter new exp :");
        	int newExp = sc.nextInt();
        	
        	Employee emp1 = new Employee(
        		updateId, newName, newCity, newExp
        	
        	);
        	
        	System.out.println(es.updateData(emp1));
        	
            break;
            
        case  4 :
        	
        	System.out.println("Enter employee id to delete :");
        	
        	int deleteId = sc.nextInt();
        	
        	String deleteResult = es.deleteData(deleteId);

        	System.out.println(deleteResult);
        	
        	
        	default :
        		System.out.println("Invalid choice...!");
            
            
        }
 
        sc.close();


      
    }
}

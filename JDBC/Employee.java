package org.snad;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class Employee {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		try {
			Class.forName("org.postgresql.Driver");
			Connection con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/Demo","postgres","root");
			System.out.println("Welcome to Employee Management System");
			System.out.println("1.Add Employee");
			System.out.println("2.Update Employee salary");
			System.out.println("3.Delete Employee");
			System.out.println("4.Display All Employees");
			int n= sc.nextInt();
			switch(n) {
				case 1 :{
					PreparedStatement ps = con.prepareStatement("insert into Employee values(?,?,?,?,?)");
					System.out.println("Enter the Detail Id,Name,Email,Department,Salary ");
					int id = sc.nextInt();
						ps.setInt(1, id);
					String name = sc.next();
						ps.setString(2, name);
					String email = sc.next();
					if(email.contains("@")) {
						ps.setString(3, email);
					}else {
						System.out.println("email must be contain @");
					}
					String depart = sc.next();
						ps.setString(4, depart);
					int salary = sc.nextInt();
					if(salary>15000) {
						ps.setInt(5, salary);
					}else {
						System.out.println("Salary should be greater than 15000 ");
					}	
					ps.executeUpdate();
					System.out.println("Employee Added...");
					break;
				}
				case 2 :{
					PreparedStatement ps = con.prepareStatement("update Employee set salary = ? where empId = ?");
					System.out.println("enter updated salary and id");
					int sal = sc.nextInt();
					ps.setInt(1, sal);
					int id = sc.nextInt();
					ps.setInt(2, id);
					ps.executeUpdate();
					System.out.println("Salary Updated...");
					break;
				}
				case 3 : {
					PreparedStatement ps = con.prepareStatement("delete from Employee where empId = ?");
					System.out.println("Enter id to delete");
					int id = sc.nextInt();
					ps.setInt(1, id);
					ps.executeUpdate();
					System.out.println("Employee Deleted...");
					break;
				}
				case 4 :{
					Statement st = con.createStatement();
					ResultSet rs = st.executeQuery("select * from Employee");
					while(rs.next()) {
						System.out.println("Id = " +rs.getInt(1)+",Name = " +rs.getString(2)+",Email = " +rs.getString(3)+",Department = "+rs.getString(4)+",Salary = "+rs.getInt(5));
					}
					break;
				}
				default : {
					System.out.println("Invalid Choice..! Choose Correct One");
				}
			}	
			con.close();
			sc.close();
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			//e.printStackTrace();
		}
		
	}


}

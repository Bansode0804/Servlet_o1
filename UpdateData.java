package com.rt;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class UpdateData extends HttpServlet{
	
	@Override
	protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		
		System.out.println("welcome to update page");
		
		
		int id = Integer.parseInt(req.getParameter("id")); 
	    String name = req.getParameter("name");
	    int salary = Integer.parseInt(req.getParameter("salary"));
	    String address = req.getParameter("address");
	    
	     System.out.println(id);
	     System.out.println(name);
	     System.out.println(salary);
	     System.out.println(address);
	     
	     
	     
	     try {
				Class.forName("com.mysql.cj.jdbc.Driver");
				
				Connection con = DriverManager.getConnection(
					    "jdbc:mysql://localhost:3306/substance","root","Bansode@123");
				
				String query = "UPDATE sub SET name = ?, salary = ?, address = ? WHERE id = ?";
				
				PreparedStatement pst = con.prepareStatement(query);
				pst.setString(1, name);
				pst.setInt(2, salary);
				pst.setString(3, address);
				pst.setInt(4, id);

				int result = pst.executeUpdate();
				 System.out.println(result);
				 if (result == 1) {
					 System.out.println("success");
					
				}else {
					System.out.println("fail");
				}
				
				 
				
				
				 con.close();
				
			} catch (ClassNotFoundException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
	     
	     
	     
	     
		

		
	}

}

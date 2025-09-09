package com.rt;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class RegisterData extends HttpServlet {
	
	@Override
	protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {


		
		System.out.println("Welcome to register data servlet page");
		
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
			
			String querry = "insert into sub (id,name,salary,address) values(?,?,?,?)";
			
			PreparedStatement ps = con.prepareStatement(querry);
			
			ps.setInt(1, id);
			ps.setString(2, name);
			ps.setInt(3,salary);
			ps.setString(4,address);
			
			 int result = ps.executeUpdate();
			 System.out.println(result);
			
			 
			 if (result == 1) {
				 req.setAttribute("msg", "registrstion successfully....");
				 RequestDispatcher rd = req.getRequestDispatcher("register.jsp");
				 rd.forward(req, resp);
			}else {
                  req.setAttribute("msg", "registrstion fail....");
                  RequestDispatcher rd = req.getRequestDispatcher("register.jsp");
                  rd.forward(req, resp);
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

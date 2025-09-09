package com.rt;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class DisplayAllData extends HttpServlet {
	
	
	
	@Override
	protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		 System.out.println("welcome toview all page");
		
		 try {
				Class.forName("com.mysql.cj.jdbc.Driver");
				
				Connection con = DriverManager.getConnection(
					    "jdbc:mysql://localhost:3306/substance","root","Bansode@123");
				
				String query = "select * from sub";
				
				PreparedStatement pst = con.prepareStatement(query);
				
				ResultSet rs = pst.executeQuery();
				
				List<Substance> list = new ArrayList<Substance>();
				 
				while (rs.next()) {
				    int id = rs.getInt(1);
				    String name = rs.getString(2);
				    int salary = rs.getInt(3);
				    String address = rs.getString(4);

				    Substance s = new Substance(id, name, salary, address);
				    list.add(s);
				}
				req.setAttribute("list", list);
				RequestDispatcher rd = req.getRequestDispatcher("displayAll.jsp");
				rd.forward(req, resp);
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

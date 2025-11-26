package com.app;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

/**
 * Servlet implementation class ViewOneEmployee
 */
@WebServlet("/ViewOneEmployee")
public class ViewOneEmployee extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ViewOneEmployee() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.setContentType("text/html");
		PrintWriter writer = response.getWriter();
		HttpSession session = request.getSession(false);
		if( session==null || session.getAttribute("userid")==null)
		{
			 response.sendRedirect("index.html");
		}
	   
        int id=Integer.parseInt(request.getParameter("id"));
        try {
        	Class.forName("com.mysql.cj.jdbc.Driver");
        	
        	String query ="select  * from  employee where id=? ";
        	 String URL = "jdbc:mysql://localhost:3306/mydb1";
             String USER = "root";
             String PASSWORD = "123456";
			Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
			PreparedStatement pst = con.prepareStatement(query);
			pst.setInt(1,id);
			ResultSet rs =pst.executeQuery();
			if (rs.next()) {

				writer.println("<h2>Employee Details</h2>");

				writer.println("<table border='1' cellpadding='10'>");
				writer.println(
						"<tr><th>ID</th><th>Name</th><th>Age</th><th>Role</th><th>Email</th><th>Address</th></tr>");

				writer.println("<tr>");
				writer.println("<td>" + rs.getInt("id") + "</td>");
				writer.println("<td>" + rs.getString("name") + "</td>");
				writer.println("<td>" + rs.getInt("age") + "</td>");
				writer.println("<td>" + rs.getString("designation") + "</td>");
				writer.println("<td>" + rs.getString("email") + "</td>");
				writer.println("<td>" + rs.getString("address") + "</td>");
				writer.println("</tr>");

				writer.println("</table>");

			} else {
				writer.println("<h3>No employee found with ID: " + id + "</h3>");
			}
			writer.println("<a href='index.html'>Go to Home</a>");
			writer.println("<a href='index.html'>Home</a>");
			

		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}

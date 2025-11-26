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

/**
 * Servlet implementation class Registeration
 */
@WebServlet("/Registeration")
public class Registeration extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Registeration() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		HttpSession session = request.getSession(false);
		if( session==null || session.getAttribute("userid")==null)
		{
			 response.sendRedirect("index.html");
		}

		    String URL = "jdbc:mysql://localhost:3306/mydb1";
	        String USER = "root";
	        String PASSWORD = "123456";
	        
	        int id=Integer.parseInt(request.getParameter("id"));
	        int age = Integer.parseInt(request.getParameter("age"));
	        String email = request.getParameter("email");
	        String name = request.getParameter("name");
	        String address = request.getParameter("address");
	        String designation=request.getParameter("designation");
            try {
            	Class.forName("com.mysql.cj.jdbc.Driver");
            	
            	String query ="insert into employee values (?,?,?,?,?,?)";
				Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
				PreparedStatement pst = con.prepareStatement(query);
				pst.setInt(1,id);
				pst.setString(2, name);
				pst.setInt(3, age);
				pst.setString(4,designation);
				pst.setString(5, email);
				pst.setString(6, address);
				int rows =pst.executeUpdate();
			
				out.println("<h1>"+rows+"</h1>");
				out.println("<a href='index.html'>Home</a>");
				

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

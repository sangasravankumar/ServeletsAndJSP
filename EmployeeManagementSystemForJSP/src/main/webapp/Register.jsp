<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.sql.*, jakarta.servlet.http.*" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Registration</title>
</head>
<body>
<%
    response.setContentType("text/html");
if (session == null || session.getAttribute("userid") == null) {
    out.println("<h3 style='color:red'>Error: You must login first!</h3>");
    out.println("<a href='index.html'>Login</a>");
    return; // stop further execution
}

    // Database details
    String URL = "jdbc:mysql://localhost:3306/mydb1";
    String USER = "root";
    String PASSWORD = "123456";

    // Reading form parameters
    int id = Integer.parseInt(request.getParameter("id"));
    int age = Integer.parseInt(request.getParameter("age"));
    String name = request.getParameter("name");
    String email = request.getParameter("email");
    String address = request.getParameter("address");
    String designation = request.getParameter("designation");

    try {
        Class.forName("com.mysql.cj.jdbc.Driver");
        String query = "INSERT INTO employee (id, name, age, designation, email, address) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement pst = con.prepareStatement(query)) {

            pst.setInt(1, id);
            pst.setString(2, name);
            pst.setInt(3, age);
            pst.setString(4, designation);
            pst.setString(5, email);
            pst.setString(6, address);

            int rows = pst.executeUpdate();

            if (rows > 0) {
                out.println("<h2>Employee registered successfully!</h2>");
            } else {
                out.println("<h2>Registration failed. Try again!</h2>");
            }
        }
    } catch (Exception e) {
        out.println("<h3 style='color:red;'>Error: " + e.getMessage() + "</h3>");
        e.printStackTrace();
    }
%>

<a href="index.html">Home</a>
</body>
</html>

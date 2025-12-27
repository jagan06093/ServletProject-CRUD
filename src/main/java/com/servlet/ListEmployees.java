package com.servlet;

import java.io.*;
import java.sql.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;

public class ListEmployees extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<h2>Employee List</h2>");
        out.println("<a href='add.html'>Add New Employee</a><br><br>");
        out.println("<a href='update.html'>Update Employee</a><br><br>");
        out.println("<a href='delete.html'>Delete Employee</a><br><br>");
        out.println("<a href='index.html'>Home</a><br><br>");
        out.println("<table border='1'><tr><th>ID</th><th>Name</th><th>Dept</th><th>Salary</th></tr>");

        try (Connection con = DBConnection.getConnection()) {
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM employee ORDER BY id");

            while (rs.next()) {
                out.printf("<tr><td>%d</td><td>%s</td><td>%s</td><td>%d</td></tr>",
                    rs.getInt("id"), rs.getString("name"), rs.getString("department"), rs.getInt("salary"));
            }

            out.println("</table>");
        } catch (Exception e) {
            out.println("<h3>Error: " + e.getMessage() + "</h3>");
        }
    }
}

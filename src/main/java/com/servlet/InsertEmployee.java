package com.servlet;

import java.io.*;
import java.sql.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;

public class InsertEmployee extends HttpServlet {
    protected void doPost(HttpServletRequest request , HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String name = request.getParameter("name");
        String dept = request.getParameter("department");
        int salary = Integer.parseInt(request.getParameter("salary"));

        try (Connection con = DBConnection.getConnection()) {
            PreparedStatement ps = con.prepareStatement("insert into  employee(name, department, salary) values (?, ?, ?)");
            ps.setString(1, name);
            ps.setString(2, dept);
            ps.setInt(3, salary);
            ps.executeUpdate();

            out.println("<h3>Employee Added Successfully!</h3>");
            out.println("<a href='list'>View Employees</a>");
        } catch (Exception e) {
            out.println("<h3>Error: " + e.getMessage() + "</h3>");
        }
    }
}
package com.servlet;

import java.io.*;
import java.sql.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;

public class UpdateEmployee extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        int id = Integer.parseInt(request.getParameter("id"));
        String name = request.getParameter("name");
        String department = request.getParameter("department");
        int salary = Integer.parseInt(request.getParameter("salary"));

        try (Connection con = DBConnection.getConnection()) {
            String query = "update employee set name=?, department=?, salary=? where id=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, name);
            ps.setString(2, department);
            ps.setInt(3, salary);
            ps.setInt(4, id);

            int rows = ps.executeUpdate();
         
            if (rows > 0) {
                out.println("<h3>Employee Updated Successfully!</h3>");
            } else {
                out.println("<h3>No Employee found with ID: " + id + "</h3>");
            }
            out.println("<a href='list'>View Employees</a>");
           
        } catch (Exception e) {
           
            out.println("<h3>Error: " + e.getMessage() + "</h3>");
           
        }
    }
}

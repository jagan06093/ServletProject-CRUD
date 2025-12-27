package com.servlet;

import java.io.*;
import java.sql.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;

public class DeleteEmployee extends HttpServlet {
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		response.setContentType("text/html");
		PrintWriter out = response.getWriter();

		int id = Integer.parseInt(request.getParameter("id"));

		try (Connection con = DBConnection.getConnection()) {
			String query = "delete from employee where id=?";
			PreparedStatement ps = con.prepareStatement(query);
			ps.setInt(1, id);

			int rows = ps.executeUpdate();

			if (rows > 0) {
				out.println("<h3>Employee Deleted Successfully!</h3>");
			} else {
				out.println("<h3>No Employee found with ID: " + id + "</h3>");
			}
			out.println("<a href='list'>View Employees</a>");

		} catch (Exception e) {

			out.println("<h3>Error: " + e.getMessage() + "</h3>");

		}
	}
}

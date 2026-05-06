package com.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/students")
public class StudentServlet extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {

		response.setContentType("text/html");
		PrintWriter out = response.getWriter();

		out.println("<html><body>");
		out.println("<h2>Student List</h2>");

		try {
			Connection con = DBConnection.getConnection();

			String query = "SELECT * FROM students";
			PreparedStatement ps = con.prepareStatement(query);

			ResultSet rs = ps.executeQuery();

			out.println("<table border='1' cellpadding='10'>");
			out.println("<tr><th>ID</th><th>Name</th><th>Email</th><th>Action</th></tr>");

			while (rs.next()) {
				out.println("<tr>");
				out.println("<td>" + rs.getInt("id") + "</td>");
				out.println("<td>" + rs.getString("full_name") + "</td>");
				out.println("<td>" + rs.getString("email") + "</td>");
				out.println("<td><a href='delete?id=" + rs.getInt("id") + "'>Delete</a></td>");
				out.println("</tr>");
			}

			out.println("</table>");

			con.close();

		} catch (Exception e) {
			e.printStackTrace();
			out.println("<h3>Error fetching data</h3>");
		}

		out.println("</body></html>");
	}
}
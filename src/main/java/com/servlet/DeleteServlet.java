package com.servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/delete")
public class DeleteServlet extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {

		String id = request.getParameter("id");

		try {
			Connection con = DBConnection.getConnection();

			String sql = "DELETE FROM students WHERE id=?";
			PreparedStatement ps = con.prepareStatement(sql);

			ps.setInt(1, Integer.parseInt(id));

			ps.executeUpdate();

			con.close();

			response.sendRedirect("students");

		} catch (Exception e) {
			e.printStackTrace();
			response.getWriter().println("Error deleting record");
		}
	}
}
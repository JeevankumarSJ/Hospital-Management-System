package com.hms;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;
import java.io.*;
import java.sql.*;

@WebServlet("/ViewAppointmentsServlet")
public class ViewAppointmentsServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<html><head><title>Appointments List</title></head><body>");
        out.println("<h2>📅 Appointments</h2>");

        try {
            Connection conn = DBConnect.getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM appointments");

            out.println("<table border='1' cellpadding='8'>");
            out.println("<tr>");
            out.println("<th>Patient Name</th>");
            out.println("<th>Doctor Name</th>");
            out.println("<th>Date</th>");
            out.println("<th>Time</th>");
            out.println("<th>Issue</th>");
            out.println("</tr>");

            while (rs.next()) {
                out.println("<tr>");
                out.println("<td>" + rs.getString("patient_name") + "</td>");
                out.println("<td>" + rs.getString("doctor_name") + "</td>");
                out.println("<td>" + rs.getDate("appointment_date") + "</td>");
                out.println("<td>" + rs.getTime("appointment_time") + "</td>");
                out.println("<td>" + rs.getString("issue") + "</td>");
                out.println("</tr>");
            }

            out.println("</table>");
            out.println("<br><a href='viewRecords.html'>⬅ Back</a>");

            conn.close();

        } catch (Exception e) {
            out.println("<h3>Error: " + e.getMessage() + "</h3>");
        }

        out.println("</body></html>");
    }
}

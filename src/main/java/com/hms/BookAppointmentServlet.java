package com.hms;

import java.io.*;
import java.sql.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;

@WebServlet("/BookAppointmentServlet")
public class BookAppointmentServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String patientName = request.getParameter("patientName");
        String doctorName = request.getParameter("doctorName");
        String dateStr = request.getParameter("date");
        String timeStr = request.getParameter("time");
        String issue = request.getParameter("issue");

        if(timeStr.length() == 5){
            timeStr = timeStr + ":00";
        }

        java.sql.Date appointmentDate = java.sql.Date.valueOf(dateStr);
        java.sql.Time appointmentTime = java.sql.Time.valueOf(timeStr);

        try {

            Connection conn = DBConnect.getConnection();

            PreparedStatement check = conn.prepareStatement(
                "SELECT COUNT(*) FROM appointments WHERE doctor_name=? AND appointment_date=? AND appointment_time=?"
            );

            check.setString(1, doctorName);
            check.setDate(2, appointmentDate);
            check.setTime(3, appointmentTime);

            ResultSet rs = check.executeQuery();
            rs.next();

            if(rs.getInt(1) == 0){

                PreparedStatement ps = conn.prepareStatement(
                    "INSERT INTO appointments (patient_name, doctor_name, appointment_date, appointment_time, issue) VALUES (?, ?, ?, ?, ?)"
                );

                ps.setString(1, patientName);
                ps.setString(2, doctorName);
                ps.setDate(3, appointmentDate);
                ps.setTime(4, appointmentTime);
                ps.setString(5, issue);

                int result = ps.executeUpdate();

                if(result > 0){
                    response.sendRedirect(request.getContextPath() + "/success.html");
                }

            } else {

            	response.sendRedirect(request.getContextPath() + "/appointments.html?status=busy");

            }

            conn.close();

        } catch(Exception e){
            e.printStackTrace();
        }
    }
}

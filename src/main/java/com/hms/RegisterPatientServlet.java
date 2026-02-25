package com.hms;

import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;
import java.sql.*;

@WebServlet("/RegisterPatientServlet")
public class RegisterPatientServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        

        String name = request.getParameter("name");
        String age = request.getParameter("age");
        String gender = request.getParameter("gender");
        String bloodGroup = request.getParameter("bloodGroup");
        String issue = request.getParameter("issue");


        try {
            Connection conn = DBConnect.getConnection();
            String sql = "INSERT INTO patients (name, age, gender, blood_group, issue) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, name);
            ps.setInt(2, Integer.parseInt(age));
            ps.setString(3, gender);
            ps.setString(4, bloodGroup);
            ps.setString(5, issue);
            
            int result = ps.executeUpdate();
            
            if(result > 0){
                response.sendRedirect("success.html");
            }

            conn.close();
        } catch (Exception e) {
        	 e.printStackTrace(); 
        }
    }
}

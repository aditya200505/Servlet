package com.aditya.servlet;

import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;

@WebServlet("/student-register")
public class StudentRegistrationServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String name = request.getParameter("name");
        String ageText = request.getParameter("age");
        String course = request.getParameter("course");
        String gender = request.getParameter("gender");

        int age = 0;
        try {
            age = Integer.parseInt(ageText);
        } catch (Exception e) {
            // keep default 0
        }

        out.println("<html><body>");
        out.println("<h2>Student Registration Details</h2>");
        out.println("<p><b>Name:</b> " + safe(name) + "</p>");
        out.println("<p><b>Age:</b> " + age + "</p>");
        out.println("<p><b>Course:</b> " + safe(course) + "</p>");
        out.println("<p><b>Gender:</b> " + safe(gender) + "</p>");
        out.println("</body></html>");
    }

    private String safe(String value) {
        return value == null ? "" : value;
    }
}

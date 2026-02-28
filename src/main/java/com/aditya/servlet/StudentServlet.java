package com.aditya.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/student")
public class StudentServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        String name = request.getParameter("name");
        String roll = request.getParameter("roll");
        String course = request.getParameter("course");

        out.println("<html><body>");
        out.println("<h2>Student Details</h2>");
        out.println("<hr>");
        out.println("<p><b>Name:</b> " + valueOrEmpty(name) + "</p>");
        out.println("<p><b>Roll No:</b> " + valueOrEmpty(roll) + "</p>");
        out.println("<p><b>Course:</b> " + valueOrEmpty(course) + "</p>");
        out.println("<hr>");
        out.println("</body></html>");
    }

    private String valueOrEmpty(String value) {
        return value == null ? "" : value;
    }
}

package com.aditya.servlet;

import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;

@WebServlet("/employee")
public class EmployeeServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String name = request.getParameter("name");
        String salary = request.getParameter("salary");
        String department = request.getParameter("department");

        out.println("<html><body>");
        out.println("<h2>Employee Details</h2>");
        out.println("<table border='1' cellpadding='6'>");
        out.println("<tr><th>Name</th><th>Salary</th><th>Department</th></tr>");
        out.println("<tr>");
        out.println("<td>" + safe(name) + "</td>");
        out.println("<td>" + safe(salary) + "</td>");
        out.println("<td>" + safe(department) + "</td>");
        out.println("</tr>");
        out.println("</table>");
        out.println("</body></html>");
    }

    private String safe(String value) {
        return value == null ? "" : value;
    }
}

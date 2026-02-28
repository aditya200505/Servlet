package com.aditya.servlet;

import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;

@WebServlet("/course")
public class CourseServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String name = request.getParameter("name");
        String course = request.getParameter("course");

        out.println("<html><body>");
        out.println("<h2>Course Selection Result</h2>");
        out.println("Name: " + name + "<br>");
        out.println("Selected Course: " + course);
        out.println("</body></html>");
    }
}
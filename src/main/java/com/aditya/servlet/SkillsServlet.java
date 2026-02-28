package com.aditya.servlet;

import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;

@WebServlet("/skills")
public class SkillsServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String name = request.getParameter("name");

        // Important: Use getParameterValues()
        String[] skills = request.getParameterValues("skills");

        out.println("<html><body>");
        out.println("<h2>Skills Selected</h2>");
        out.println("Name: " + name + "<br><br>");

        if (skills != null) {
            out.println("Skills:<br>");
            for (String skill : skills) {
                out.println(skill + "<br>");
            }
        } else {
            out.println("No skills selected.");
        }

        out.println("</body></html>");
    }
}
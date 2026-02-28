package com.aditya.servlet;

import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;

@WebServlet("/method")
public class MethodServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String methodUsed = request.getMethod();
        String name = request.getParameter("name");

        out.println("<html><body>");
        out.println("<h2>HTTP Method Result</h2>");
        out.println("Name: " + name + "<br>");
        out.println("HTTP Method Used: <b>" + methodUsed + "</b>");
        out.println("</body></html>");
    }
}
package com.aditya.servlet;

import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;

@WebServlet("/multiply")
public class MultiplyServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        double num1 = parseDouble(request.getParameter("num1"));
        double num2 = parseDouble(request.getParameter("num2"));
        double result = num1 * num2;

        out.println("<html><body>");
        out.println("<h2>Multiplication Result</h2>");
        out.println(num1 + " x " + num2 + " = <b>" + result + "</b>");
        out.println("</body></html>");
    }

    private double parseDouble(String value) {
        try {
            return Double.parseDouble(value);
        } catch (Exception e) {
            return 0;
        }
    }
}

package com.aditya.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/greater")
public class GreaterServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        String num1Raw = request.getParameter("num1");
        String num2Raw = request.getParameter("num2");

        try {
            int n1 = Integer.parseInt(num1Raw);
            int n2 = Integer.parseInt(num2Raw);
            int greater = Math.max(n1, n2);

            out.println("<h2>Greater Number Result</h2>");
            out.println("Number 1: " + n1 + "<br>");
            out.println("Number 2: " + n2 + "<br>");
            out.println("Greater Number: " + greater);
        } catch (NumberFormatException ex) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            out.println("<h2>Invalid Input</h2>");
            out.println("Please enter valid integers for num1 and num2.");
        }
    }
}

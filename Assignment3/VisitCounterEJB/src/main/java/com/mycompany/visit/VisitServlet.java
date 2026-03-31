/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package com.mycompany.visit;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.ejb.EJB;
import java.io.IOException;

@WebServlet("/VisitServlet")
public class VisitServlet extends HttpServlet {
    @EJB
    VisitCounterBean counter;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String ip = request.getRemoteAddr();
        int visits = counter.countVisit(ip);

        response.getWriter().println("IP: " + ip);
        response.getWriter().println("Visits: " + visits);
    }
}
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package com.mycompany.servlet;

import com.mycompany.ejb.ShopBean;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.ejb.EJB;
import java.io.IOException;

@WebServlet("/ShopServlet")
public class ShopServlet extends HttpServlet {

    @EJB
    ShopBean bean;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        try {
            if ("addCategory".equals(action)) {
                bean.addCategory(
                    Integer.parseInt(request.getParameter("cid")),
                    request.getParameter("cname"));
            }

            if ("addProduct".equals(action)) {
                bean.addProduct(
                    Integer.parseInt(request.getParameter("pid")),
                    request.getParameter("pname"),
                    Double.parseDouble(request.getParameter("price")),
                    Integer.parseInt(request.getParameter("stock")),
                    Integer.parseInt(request.getParameter("cid")));
            }

            if ("deleteCategory".equals(action)) {
                bean.deleteCategory(
                    Integer.parseInt(request.getParameter("cid")));
            }

            if ("deleteProduct".equals(action)) {
                bean.deleteProduct(
                    Integer.parseInt(request.getParameter("pid")));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        response.sendRedirect("index.jsp");
    }
}
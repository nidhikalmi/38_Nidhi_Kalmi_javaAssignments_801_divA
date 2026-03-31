package servlets;

import ejb.BookEJB;
import jakarta.ejb.EJB;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;
import java.io.IOException;
import java.util.ArrayList;
import model.CartItem;

@WebServlet("/CheckoutServlet")
public class CheckoutServlet extends HttpServlet {

    @EJB
    BookEJB be;

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        try {

            HttpSession session = request.getSession();
            ArrayList<CartItem> cart
                    = (ArrayList<CartItem>) session.getAttribute("cart");

            int orderId = be.createOrder();

            double total = 0;

            for (CartItem item : cart) {
                be.addOrderItem(orderId, item);
                total += item.getTotal();
            }

            session.removeAttribute("cart");

            request.setAttribute("total", total);
            request.getRequestDispatcher("bill.jsp")
                    .forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

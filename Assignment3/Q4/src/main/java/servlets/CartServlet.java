package servlets;

import ejb.BookEJB;
import jakarta.ejb.EJB;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;
import java.io.IOException;
import java.util.ArrayList;
import model.CartItem;

@WebServlet("/CartServlet")
public class CartServlet extends HttpServlet {

    @EJB
    BookEJB be;

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        try {

            HttpSession session = request.getSession();

            ArrayList<CartItem> cart
                    = (ArrayList<CartItem>) session.getAttribute("cart");

            if (cart == null) {
                cart = new ArrayList<>();
            }

            int bookId = Integer.parseInt(request.getParameter("bookId"));
            int qty = Integer.parseInt(request.getParameter("qty"));

            CartItem item = be.getBookById(bookId);

            boolean found = false;

            for (CartItem ci : cart) {
                if (ci.getBookId() == bookId) {
                    ci.setQuantity(ci.getQuantity() + qty);
                    found = true;
                    break;
                }
            }

            if (!found) {
                item.setQuantity(qty);
                cart.add(item);
            }

            session.setAttribute("cart", cart);

            response.sendRedirect(request.getHeader("referer"));
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

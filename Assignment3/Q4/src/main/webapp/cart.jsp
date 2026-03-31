<%-- 
    Document   : cart
    Created on : 24-Feb-2026, 12:01:47 pm
    Author     : root
--%>
<%@page import="java.util.ArrayList"%>
<%@page import="model.CartItem"%>

<h2>Your Cart</h2>

<%
    ArrayList<CartItem> cart
            = (ArrayList<CartItem>) session.getAttribute("cart");

    double total = 0;

    if (cart != null) {
%>

<table border="1">
    <tr>
        <th>Name</th>
        <th>Price</th>
        <th>Qty</th>
        <th>Total</th>
    </tr>

    <%
        for (CartItem item : cart) {
            total += item.getTotal();
    %>

    <tr>
        <td><%= item.getBookName()%></td>
        <td><%= item.getPrice()%></td>
        <td><%= item.getQuantity()%></td>
        <td><%= item.getTotal()%></td>
    </tr>

    <% }%>

    <tr>
        <td colspan="3">Grand Total</td>
        <td><%= total%></td>
    </tr>

</table>

<br>
<a href="CheckoutServlet">Checkout</a>

<% } else { %>
Cart is Empty.
<% }%>

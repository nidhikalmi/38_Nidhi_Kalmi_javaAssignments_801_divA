<%@page import="java.sql.ResultSet"%>
<%@page import="ejb.BookEJB"%>
<%@page import="javax.naming.InitialContext"%>

<h1>Book Shop</h1>

<table border="1">
    <tr>
        <th>Name</th>
        <th>Author</th>
        <th>Price</th>
        <th>Add</th>
    </tr>

    <%
        InitialContext ic = new InitialContext();
        BookEJB be = (BookEJB) ic.lookup("java:module/BookEJB");

        ResultSet rs = be.getBooks();

        while (rs.next()) {
    %>

    <tr>
    <form action="CartServlet" method="post">
        <td><%= rs.getString("book_name")%></td>
        <td><%= rs.getString("author")%></td>
        <td><%= rs.getDouble("price")%></td>

        <td>
            <input type="hidden" name="bookId"
                   value="<%= rs.getInt("book_id")%>">
            Qty: <input type="number" name="qty" min="1" value="1">
            <input type="submit" value="Add to Cart">
        </td>
    </form>
</tr>

<% }%>

</table>

<br>
<a href="cart.jsp">View Cart</a>
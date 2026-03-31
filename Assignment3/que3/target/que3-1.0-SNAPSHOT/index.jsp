<%-- 
    Document   : index
    Created on : 25-Feb-2026, 8:46:03 am
    Author     : root
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.sql.*"%>
<%@page import="com.mycompany.ejb.ShopBean"%>
<jsp:useBean id="b" class="com.mycompany.ejb.ShopBean" />

<h2>Category</h2>
<form action="ShopServlet" method="post">
    ID: <input name="cid">
    Name: <input name="cname">
    <button name="action" value="addCategory">Add Category</button>
</form>

<form action="ShopServlet" method="post">
    Delete ID: <input name="cid">
    <button name="action" value="deleteCategory">Delete Category</button>
</form>

<h2>Product</h2>
<form action="ShopServlet" method="post">
    ID: <input name="pid">
    Name: <input name="pname">
    Price: <input name="price">
    Stock: <input name="stock">
    Category ID: <input name="cid">
    <button name="action" value="addProduct">Add Product</button>
</form>

<form action="ShopServlet" method="post">
    Delete Product ID: <input name="pid">
    <button name="action" value="deleteProduct">Delete Product</button>
</form>

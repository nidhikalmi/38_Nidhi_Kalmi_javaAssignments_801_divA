<%-- 
    Document   : index
    Created on : 24-Feb-2026, 11:06:41 am
    Author     : root
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<html>
<body>
<h2>Currency Converter</h2>

<form action="ConvertServlet" method="post">
From: <input type="text" name="from"><br><br>
To: <input type="text" name="to"><br><br>
Amount: <input type="text" name="amount"><br><br>
<input type="submit" value="Convert">
</form>

</body>
</html>
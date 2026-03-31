

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Currency Converter</title>
</head>
<body>

<h2>Currency Converter</h2>

<form action="convert" method="post">
    From: <input type="text" name="from" placeholder="USD"><br><br>
    To: <input type="text" name="to" placeholder="INR"><br><br>
    Amount: <input type="text" name="amount"><br><br>

    <button type="submit">Convert</button>
</form>

</body>
</html>

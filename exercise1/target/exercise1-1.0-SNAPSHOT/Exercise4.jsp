<%--
  Created by IntelliJ IDEA.
  User: linht
  Date: 02/09/2025
  Time: 11:04 pm
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Currency Converter</title>
    <style>
        body{
            font-family: Arial;
            background-color: #f4f4f4;
            margin: 0;
            padding: 20px;
        }
        form{
            max-width: 400px;
            margin: auto;
            padding: 20px;
            background: white;
            border-radius: 8px;
            box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);
        }
        input[type="text"], input[type="submit"] {
            width: 100%;
            padding: 10px;
            margin: 10px 0;
            border: 1px solid #ccc;
            border-radius: 4px;
        }
    </style>
</head>
<body>
<h2>Chuyển đổi tiền tệ</h2>
<form action="Exercise4" method="post">
    <label for="rate">Rate</label>
    <input placeholder="Rate" type="text" name="rate" id="rate">
    <label for="usd" >USD</label>
    <input placeholder="USD" type="text" value="" name="usd" id="usd">
    <input type="submit" value="Convert">
</form>
</body>
</html>

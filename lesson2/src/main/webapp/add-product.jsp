<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head><title>Thêm sản phẩm</title>
<style>
    input{
        width: 400px;
        height:  40px;
        padding: 10px;
        margin: 20px auto;

    }
    #mota{ width: 400px;
    height: 400px}
</style></head>
<body>
<h2>Thêm mới sản phẩm</h2>
<form action="exercise4" method="post">
    Mã sản phẩm:<br> <input type="text" name="id" required><br>
    Tên sản phẩm:<br> <input type="text" name="name" required><br>
    Mô tả: <br><input id="mota" type="text" name="description" required><br>
    Giá:<br> <input type="text" name="price" required><br>
    Link ảnh:<br> <input type="text" name="image" required><br>
    <input style="background-color: #4cae4c" type="submit" value="Thêm sản phẩm">
</form>
</body>
</html>

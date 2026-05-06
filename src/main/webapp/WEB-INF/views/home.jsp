<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!doctype html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Bài 2 - CookieValue</title>
</head>
<body>
<h1>${msg}</h1>

<form action="<%= request.getContextPath() %>/save-name" method="post">
    <input name="guestName" placeholder="Nhập tên khách hàng">
    <button type="submit">Lưu tên vào cookie</button>
</form>
</body>
</html>

<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/register.css">
    <title>Register</title>
</head>
<body>

<h2>Register</h2>

<p style="color:red;">${error}</p>
<p style="color:green;">${success}</p>

<form action="register" method="post">

    <input type="text" name="name" placeholder="Name" required><br><br>

    <input type="text" name="email" placeholder="Email" required><br><br>

    <input type="password" name="password" placeholder="Password" required><br><br>

    <button type="submit">Register</button>

</form>

<a href="login">Already have account? Login</a>

</body>
</html>

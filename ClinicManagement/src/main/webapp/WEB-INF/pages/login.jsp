<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Login</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/login.css">
</head>
<body>

<div class="container">

    <h2>Login</h2>

    <p style="color:green;">${success}</p>
    <p style="color:red;">${error}</p>

    <form action="login" method="post">

        <input type="text" name="email" placeholder="Email" required>
        <input type="password" name="password" placeholder="Password" required>

        <button type="submit">Login</button>

    </form>

    <a href="register">Create new account</a>

</div>

</body>
</html>

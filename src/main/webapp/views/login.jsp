<html>
<head>
	<title>Login page</title>
</head>
<body>
	
	<h2>Login page</h2>
	
	<c:if test="${not empty ErrorLogin}">
				<h2 style="color:red">${ErrorLogin}</h2>
	</c:if>
	
	
	<form action="loginFormSubmit" method="post">
		Email :<input type="email" name="email"><br><br>
		Password :<input type="password" name="password"><br><br>
		<input type="submit" value="Send OTP"><br><br>
		If not registered....<a href="regPage">Click here</a>
	</form>
</body>
</html>
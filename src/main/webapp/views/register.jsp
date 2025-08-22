<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	
	
	<h1>Register</h1>
	
	<c:if test="${not empty SuccessMsg}">
		<h2 style="color:green">${SuccessMsg}</h2>
	</c:if>
	
	<c:if test="${not empty ErrorMsg}">
			<h2 style="color:red">${ErrorMsg}</h2>
	</c:if>
		
	<form action="regFormSubmit" method="post">
	Name:<input type="text" name="name"><br><br>
	Email :<input type="email" name="email"><br><br>
	Password :<input type="password" name="password"><br><br>
	<input type="submit" value="Register"><br><br>
	If already register...<a href="loginPage">Click here</a>
	
	
	</form>
</body>
</html>
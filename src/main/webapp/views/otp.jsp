<html>
<head>
	<title>Profile Page</title>
</head>
<body>
	
	<h3>Otp validate page</h3>
	<c:if test="${not empty SuccessOtp}">
			<h2 style="color:green">${SuccessOtp}</h2>
	</c:if>
	
	<c:if test="${not empty ErrorOTP}">
				<h2 style="color:red">${ErrorOTP}</h2>
	</c:if>
	
	<form action="verify-Otp" method="post">
		Otp:<input type="text" name="otp"><br><br>
		<input type="submit" value="otp validate">
	</form>
		
</body>
</html>
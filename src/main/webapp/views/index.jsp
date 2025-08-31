<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<html>
<head>
    <title>Welcome Page</title>
</head>
<body>
	<font color="green">${msg}</font> 
	<h2>Registration Form </h2>
	    <form action="register" method="post">
	        <table border="1" cellpadding="5" cellspacing="0">
	            <tr>
	                <td>Name:</td>
	                <td><input type="text" name="name" required/></td>
	            </tr>
	            <tr>
	                <td>Email:</td>
	                <td><input type="email" name="email" required/></td>
	            </tr>
	            <tr>
	                <td>Phone No:</td>
	                <td><input type="number" name="phno" required/></td>
	            </tr>
	            <tr>
	                <td colspan="2" align="center">
	                    <input type="submit" value="Submit"/>
	                </td>
	            </tr>
	        </table>
	    </form>
</body>
</html>

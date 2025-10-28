<%-- 
    Document   : login
    Created on : Sep 30, 2025, 10:47:47 AM
    Author     : user
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <form action="MainController" method="post">
            <p><input type="text" name="txtus" required=""/></p>
            <p><input type="password" name="txtpassword" required=""/></p>
            <p><input type="submit" name="action" value="login"></p>    
        </form>
        <p><%
              if(request.getAttribute("ERROR")!=null){
                 out.print(request.getAttribute("ERROR"));
              }    
            %>
        </p>
    </body>
</html>

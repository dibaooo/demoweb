<%-- 
    Document   : createAccount
    Created on : Sep 30, 2025, 11:33:11 AM
    Author     : user
--%>

<%@page import="dto.Account"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <%
          Account acc=(Account)session.getAttribute("USER");
          if(acc==null){
              request.getRequestDispatcher("login.jsp").forward(request, response);
          }
          else{
       %>
        <form action="MainController" method="post">
            <p>username<input type="text" name="txtus" required=""></p>
             <p>fullname<input type="text" name="txtfullname" required=""></p>
             <p>pass<input type="password" name="txtpassword" required=""></p>
             <p>email<input type="text" name="txtemail"></p> 
             <p>phone<input type="text" name="txtphone" ></p> 
             <p><select name="txtrole">
                     <option value="1">admin</option>
                     <option value="0">member</option>
                 </select></p>
                 <p><input type="submit" name="action" value="create"/></p>    
        </form>
        <%
            }
        %>
    </body>
</html>

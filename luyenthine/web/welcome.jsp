<%-- 
    Document   : welcome
    Created on : Sep 30, 2025, 11:16:05 AM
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
            <h1>Welcome <%= acc.getFullname() %></h1>
            <p><a href="#">create account</a></p>
            <p><a href="#">active members</a></p>
            <p><a href="#">inactive members</a></p>
            <p><a href="GetRoomController">booking</a></p>
            <p><a href="MainController?action=logout">logout</a></p>
            <form action="SearchController">
                <input type="text" name="txtsearch">
                <input type="submit" value="go"/>
            </form>
       <%
           }
       %>
    </body>
</html>

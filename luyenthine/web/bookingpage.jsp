<%-- 
    Document   : bookingpage
    Created on : Oct 10, 2025, 9:55:44 AM
    Author     : user
--%>

<%@page import="java.util.ArrayList"%>
<%@page import="dto.Room"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
      <p><a href="viewcart.jsp">view cart</a></p>   
      <%
        ArrayList<Room> list=(ArrayList)request.getAttribute("LIST_ROOM");
        if(list!=null && !list.isEmpty()){
           for (Room r : list) {
        %>
        <p>
            id: <%= r.getId() %><br/>
            title: <%= r.getTitle() %><br/>
            price: <%= r.getPrice() %><br/>
            <a href="AddToCartController?id=<%=r.getId()%>">add</a>
        </p>   
        <%
          }
        }
        else{
           out.print("no data");
          }
      %>
      <div style="position: fixed; bottom: 0px; height: 50px; width: 200px; background: pink">
           <%
              if(request.getAttribute("NOIDUNGQC")!=null){
                  out.print(request.getAttribute("NOIDUNGQC"));
               }
           %>          
      </div>
    </body>
</html>

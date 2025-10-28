<%-- 
    Document   : viewcart
    Created on : Oct 10, 2025, 10:48:21 AM
    Author     : user
--%>

<%@page import="dto.Account"%>
<%@page import="java.util.HashMap"%>
<%@page import="dto.Room"%>
<%@page import="dto.Room"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <%
            Account user = (Account) session.getAttribute("USER");
            if(user ==null){
            response.sendRedirect("login.jsp");
            } else {
        %>
        <%
            if(request.getAttribute("THONGBAO")!=null){
                out.print(request.getAttribute("THONGBAO"));
            
            }
           HashMap<Room, Integer> cart=(HashMap)session.getAttribute("CART");
           if(cart==null){
               out.print("your cart is empty");
           }
           else{
        %>
             <table>
                <%
                  int total=0;
                  for(Room r: cart.keySet()){
                     total +=cart.get(r)*r.getPrice();
                %>
                    
                <tr><form action="EditCartController">
                    <input type="hidden" name="txtid" value="<%= r.getId() %>"/>
                        <td><%= r.getId() %></td>
                        <td><%= r.getTitle() %></td>
                        <td><%= r.getPrice() %></td>
                        <td><%= r.getStatus() %></td>
                        <td><input type="number" name="txtquantity" min="1" value="<%= cart.get(r) %>" /></td>
                        <td><input type="submit" value="update" name="action">
                            <input type="submit" value="remove" name="action" onclick="return window.confirm('co chac yeu em?')">
                        </td>
                        </form>
                    </tr>  
                 <%
                  }
                %>
             </table>  
             <p>Tong tien can thanh toan: <%= total%> VND  </p> 
        <% 
           }
        
           
        %>
        <form action="SaveCartController">

            <% if (request.getAttribute("flag") != null) {%>
            <p>ten nguoi nhan:<input type="text" name="txtfullname" value="<%= user.getFullname()%>"></p>
            <p>phone: <input type="text" name="txtphone" value="<%= user.getPhone()%>"/></p>
                <% } else {
                %>
            <p>ten nguoi nhan:<input type="text" name="txtfullname"/></p>
            <p>phone:<input type="text" name="txtphone"/></p>
            <%
                }
            %>
            <p>
                 <input type="submit" value="Confirm Recipient" name="action"/>
                 <input type="submit" value="Complete Order" name="action"/>
             </p>
            
        </form>
            <% } %>
    </body>
</html>

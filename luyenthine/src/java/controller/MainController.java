/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */

package controller;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 *
 * @author user
 */
public class MainController extends HttpServlet {
   
   public void processRequest(HttpServletRequest request, HttpServletResponse response){
       String url="login.jsp";   //co the gan ="error.jsp"
       try{
        
        String action=request.getParameter("action");
        if(action==null) action="home";
           switch (action) {
               case"home":
                   url="login.jsp";
                   break;
               case "login":
                   url="LoginController";
                   break;
               case "logout":
                   url="LogoutController";
                   break;
               case "create":
                   url="CreateAccountController";
                   break;
           }
       }catch(Exception e){
          e.printStackTrace();
       } finally{
           try {
               request.getRequestDispatcher(url).forward(request, response);
           } catch (Exception e) {
           }
       }
   }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException {
        processRequest(request,response);
    } 

  
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException {
          processRequest(request,response);
    }

    /** 
     * Returns a short description of the servlet.
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */

package controller;

import dao.AccountDAO;
import dto.Account;
import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 *
 * @author user
 */
@WebServlet(name="LoginController", urlPatterns={"/LoginController"})
public class LoginController extends HttpServlet {
   
   public void processRequest(HttpServletRequest request, HttpServletResponse response){
       try{
         String us=request.getParameter("txtus");
         String password=request.getParameter("txtpassword");
         if(us!=null && password!=null){
             AccountDAO d=new AccountDAO();
             Account acc=d.getAccount(us, password);
             if(acc!=null){
                   if(acc.getStatus()==1 && acc.getRole()==1){
                       HttpSession session=request.getSession();
                       session.setAttribute("USER", acc);
                       request.getRequestDispatcher("welcome.jsp").forward(request, response);
                   }else{
                        request.setAttribute("ERROR", "your account is not permision");
                        request.getRequestDispatcher("login.jsp").forward(request, response);
                   }
             }else{
                request.setAttribute("ERROR", "invalid username or password");
                request.getRequestDispatcher("login.jsp").forward(request, response);
             }
                     
         }
        
       }catch(Exception e){
          e.printStackTrace();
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

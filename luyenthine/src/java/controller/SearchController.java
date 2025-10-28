/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */

package controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 *
 * @author user
 */
@WebServlet(name="SearchController", urlPatterns={"/SearchController"})
public class SearchController extends HttpServlet {
   
   public void processRequest(HttpServletRequest request, HttpServletResponse response){
       try{
         
           String keyword=request.getParameter("txtsearch");
           //ma dua lam code search o day binh nha
           ArrayList<String> list=new ArrayList<>();
 
           //de thuc hien hien thi quang cao 
           //luu keyword client tim vao cookie
           //quang cao nhung sp co ten chua keyword da tim
           Cookie c=new Cookie("quangcao", keyword);
           c.setMaxAge(9000);
           response.addCookie(c);           
           request.setAttribute("RESULT",list);
           request.getRequestDispatcher("welcome.jsp").forward(request, response);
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

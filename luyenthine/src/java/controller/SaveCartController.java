/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */

package controller;

import dao.OrderDAO;
import dto.Account;
import dto.Room;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.HashMap;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 *
 * @author Asus
 */
@WebServlet(name="SaveCartController", urlPatterns={"/SaveCartController"})
public class SaveCartController extends HttpServlet {
   
    /** 
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code> methods.
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try  {
            String ac=request.getParameter("action");
            HttpSession session = request.getSession();
            //data nay da lam o chuc nang Login
            Account user = (Account)session.getAttribute("USER");
            HashMap<Room, Integer> cart =(HashMap<Room, Integer>) session.getAttribute("CART");
            if(ac.equalsIgnoreCase("chon")){
                request.setAttribute("flag", 1);
                request.getRequestDispatcher("viewcart.jsp").forward(request, response);
           
        } else {
                OrderDAO d = new OrderDAO();
                int result = d.insertOrder(user.getFullname(), user.getPhone(), user.getUsername(), cart);
                if(result >= 1){
                    //xoa cart trong session
                    session.removeAttribute("CART");
                    request.setAttribute("THONGBAO", "Cam on da order!!");
                    request.getRequestDispatcher("viewcart.jsp").forward(request, response);
                    
                } else {
                    request.setAttribute("THONGBAO", "Error!!");
                    request.getRequestDispatcher("viewcart.jsp").forward(request, response);
                }
           }
            
        }catch(Exception e){
          e.printStackTrace();
       } 
   } 

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /** 
     * Handles the HTTP <code>GET</code> method.
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException {
        processRequest(request, response);
    } 

    /** 
     * Handles the HTTP <code>POST</code> method.
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException {
        processRequest(request, response);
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

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */

package controller;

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
 * @author user
 */
@WebServlet(name="EditCartController", urlPatterns={"/EditCartController"})
public class EditCartController extends HttpServlet {
   
   public void processRequest(HttpServletRequest request, HttpServletResponse response){
       try{
         String action=request.getParameter("action");
         String id=request.getParameter("txtid");
         String quantity=request.getParameter("txtquantity");
         HttpSession session=request.getSession();
         HashMap<Room, Integer> cart=(HashMap<Room, Integer>) session.getAttribute("CART");
         //tim id trong cart
         Room find=null;
         for(Room r: cart.keySet()){
             if(r.getId()== Integer.parseInt(id.trim())){
                 find=r;
                 break;
             }
         }
         if(find!=null){
            if(action.equalsIgnoreCase("update")){
                  cart.put(find,Integer.parseInt(quantity.trim()));
            }else{ //remove
                cart.remove(find);
            }
            //luu cart bi thay doi vao session
            session.setAttribute("CART", cart);
            request.getRequestDispatcher("viewcart.jsp").forward(request, response);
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

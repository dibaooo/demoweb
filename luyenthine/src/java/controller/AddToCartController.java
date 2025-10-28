/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */

package controller;

import dao.RoomDAO;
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
@WebServlet(name="AddToCartController", urlPatterns={"/AddToCartController"})
public class AddToCartController extends HttpServlet {
   
   public void processRequest(HttpServletRequest request, HttpServletResponse response){
       try{
         String id=request.getParameter("id");
         HttpSession session=request.getSession();
         HashMap<Room,Integer> cart=(HashMap<Room,Integer>) session.getAttribute("CART");
         //o lan add dau tien cua client cart luon null
         //luc nay ta se tao moi cart
         RoomDAO d=new RoomDAO();
         Room room=d.getRoom( Integer.parseInt(id.trim()) );
         if(cart==null){
             cart=new HashMap<>();             
             cart.put(room, 1);
         }else{// khi add sp tu lan thu 2 tro di, thi code else se run
             //kiem tra room da co trong cart chua
             Room find=null;
             for(Room r: cart.keySet()){
                 if(r.getId()==room.getId()){
                     find=r;
                     break;
                 }
             }
             if(find!=null){
                 int quantity=cart.get(find);
                 quantity++;
                 cart.put(find, quantity);
             }else{
                cart.put(room,1);
             }
         }         
         //sau khi dat room r vao cart
         //luu cart vao session de nhung lan add sau ko tao hashmap nua
         //ma sd chung cart co session
         session.setAttribute("CART", cart);
         request.getRequestDispatcher("GetRoomController").forward(request, response);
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

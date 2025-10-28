/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */

package controller;

import dao.RoomDAO;
import dto.Room;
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
@WebServlet(name="GetRoomController", urlPatterns={"/GetRoomController"})
public class GetRoomController extends HttpServlet {
   
   public void processRequest(HttpServletRequest request, HttpServletResponse response){
       try{
         //xu ly cookie  
         //tao noi dung quang cao
         //doc cookie tu request cua client
         Cookie[] arr=request.getCookies();
         String noidungquangcao="";
         if(arr!=null){
             for(Cookie c:arr){
                 if(c.getName().equalsIgnoreCase("quangcao")){
                     String keyword=c.getValue();
                     //vao data base lay cac sp dua vao keyword
                     noidungquangcao="em yeu co " + ", vi mua cho em: "+ keyword;
                 }
             }
         }
         //ket thuc xu ly cookie
         RoomDAO d=new RoomDAO();
         ArrayList<Room> list=d.getRooms();
         if(list!=null){
             request.setAttribute("LIST_ROOM", list);
             request.setAttribute("NOIDUNGQC", noidungquangcao);
             request.getRequestDispatcher("bookingpage.jsp").forward(request, response);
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

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import dbutil.DBUtils;
import dto.Account;
import dto.Room;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

/**
 *
 * @author user
 */
public class RoomDAO {
     public ArrayList<Room> getRooms(){
        Connection cn=null;
        ArrayList<Room> result=new ArrayList<>();
        try{
            cn=DBUtils.getConnection();//step 1
            if(cn!=null){
                //step 2
                String sql = "SELECT * from RoomForRent";
                PreparedStatement st=cn.prepareStatement(sql);
                ResultSet table=st.executeQuery();
                //step 3
                if(table!=null){
                    while(table.next()){
                       int id=table.getInt("id");
                       String title=table.getString("title");
                       int price=table.getInt("price");
                       int status=table.getInt("status");
                       Room r=new Room(id, title, price, status);
                       result.add(r);
                    }
                }
            }
        }catch(Exception e){
            e.printStackTrace();
        }finally{
            try {
                if(cn!=null) cn.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return result;
    }
     
     public Room getRoom(int id){
        Connection cn=null;
        Room result=null;
        try{
            cn=DBUtils.getConnection();//step 1
            if(cn!=null){
                //step 2
                String sql = "SELECT * from RoomForRent where id=?";
                PreparedStatement st=cn.prepareStatement(sql);
                st.setInt(1, id);
                ResultSet table=st.executeQuery();
                //step 3
                if(table!=null){
                    while(table.next()){
                       //int id=table.getInt("id");
                       String title=table.getString("title");
                       int price=table.getInt("price");
                       int status=table.getInt("status");
                       result=new Room(id, title, price, status);
                       
                    }
                }
            }
        }catch(Exception e){
            e.printStackTrace();
        }finally{
            try {
                if(cn!=null) cn.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return result;
    }
}

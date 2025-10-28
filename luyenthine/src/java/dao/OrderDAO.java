/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import dbutil.DBUtils;
import dto.Account;
import dto.Room;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.HashMap;

/**
 *
 * @author Asus
 */
public class OrderDAO {
    // ham nay de luu cart vao DB goi la Ordeer
    public int insertOrder(String fullname, String phone, String AccID, HashMap<Room, Integer> cart){
        int result = 0;
        
        
        Connection cn=null;

        try{
            cn=DBUtils.getConnection();//step 1
            if(cn!=null){
       // step  1. chay lenh insert
                cn.setAutoCommit(false);
       
       // step  2. chay len SELECT
                String sql="insert [dbo].[Order] values (?,?,?,?)";
                PreparedStatement st=cn.prepareStatement(sql);
                Date orderdate=new Date(System.currentTimeMillis());
                st.setDate(1, orderdate);
                st.setString(2, AccID);
                st.setString(3, fullname);
                st.setString(4, phone);
                result =st.executeUpdate();
                // lay id cua order vua chen
                if(result >= 1){
                    sql= "select top 1 ID\n" +
                         "from [OrderID]\n" +
                         "order by ID desc";
                    st=cn.prepareStatement(sql);
                    ResultSet table = st.executeQuery();
                    if(table != null && table.next()){
                        int orderid = table.getInt("ID");
        // step  3. dua vao gio hang, so luong dong, --> de chen lien tuc nhieu dong(ORDER DETAIL)
                        for (Room r : cart.keySet() ){
                            int roomid= r.getId();
                            int price= r.getPrice();
                            int quantity = cart.get(r);
                            sql="insert [dbo].[OrderDetail] values(?,?,?,?)";
                            st=cn.prepareStatement(sql);
                            st.setInt(1, orderid);
                            st.setInt(2, roomid);
                            st.setInt(3, quantity);
                            st.setInt(4, price);
                            result=st.executeUpdate();
                        }
                    }
                    
                }
                
       
                cn.commit();
                
            }
        }catch(Exception e){
            e.printStackTrace();
        }finally{
            try {
                cn.setAutoCommit(true);
                if(cn!=null) cn.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return result;
    }
    
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import dbutil.DBUtils;
import dto.Account;
import dto.Account;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

/**
 *
 * @author user
 */
public class AccountDAO {
    public Account getAccount(String username, String password){
        Connection cn=null;
        Account result=null;
        try{
            cn=DBUtils.getConnection();//step 1
            if(cn!=null){
                //step 2
                String sql = "SELECT [username]\n"
                        + "      ,[password]\n"
                        + "      ,[fullName]\n"
                        + "      ,[phone]\n"
                        + "      ,[email]\n"
                        + "      ,[status]\n"
                        + "      ,[role]\n"
                        + "  FROM [RentalDB].[dbo].[Account]\n"
                        + "  where username=? and password=? ";
                PreparedStatement st=cn.prepareStatement(sql);
                st.setString(1, username);
                st.setString(2, password);
                ResultSet table=st.executeQuery();
                //step 3
                if(table!=null){
                    while(table.next()){
                       String fullname=table.getString("FullName");
                       int role=table.getInt("Role");
                       String phone=table.getString("Phone");
                       String email=table.getString("email");
                       int status=table.getInt("status");
                       result=new Account(username, password, fullname, phone, email, status, role);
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

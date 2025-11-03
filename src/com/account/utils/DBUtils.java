package com.account.utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class DBUtils {
	
	static Connection conn=null;

    private static String Driver="com.mysql.jdbc.Driver";
    private static String url="jdbc:mysql://localhost:3306/account?useUnicode=true&characterEncoding=utf-8&useSSL=true";
    private static String user="account";
    private static String password="G2jCS8Kz2HCPGixK";

    //获取连接
    public static Connection getConn() {
        try {
            Class.forName(Driver);
            conn=DriverManager.getConnection(url,user,password);
        }catch (Exception e){
            e.printStackTrace();
        }
        return conn;
    }

    //关闭资源
    public static void close(Connection conn, Statement st, ResultSet rs){
        try {
            if (conn!=null){
                conn.close();
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        try {
            if (st!=null){
                st.close();
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        try {
            if (rs!=null){
                rs.close();
            }
        }catch (Exception e){
            e.printStackTrace();
        }
    }
	
	
	
}

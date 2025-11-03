package com.account.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.account.dao.IUserDao;
import com.account.domain.Bill;
import com.account.domain.User;
import com.account.utils.DBUtils;
import com.account.utils.DateUtils;

public class UserDaoImpl implements IUserDao {

	 	private Connection conn=null;
	    private PreparedStatement ps=null;
	    private ResultSet rs=null;
	
	@Override
	public boolean Register(String username, String password, String realname) {
        try {
        	conn=DBUtils.getConn();
    		String sql = "INSERT INTO user (username,password,realname) VALUES (?,?,?)";
				ps=conn.prepareStatement(sql);
				ps.setString(1,username);
		        ps.setString(2,password);
		        ps.setString(3,realname);
		        int row=ps.executeUpdate();
		        if (row>0){
		            return true;
		        }
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}finally {
            DBUtils.close(conn,ps,rs);
        }
		return false;
	}

	@Override
	public User Login(String username, String password) {
		 try {
	            conn=DBUtils.getConn();
	            String sql="SELECT * FROM user WHERE username=? AND password=?";
	            ps=conn.prepareStatement(sql);
	            ps.setString(1,username);
	            ps.setString(2,password);
	            rs=ps.executeQuery();
	            if (rs.next()){
	                User user=new User();
	                user.setId(rs.getInt("id"));
	                user.setUsername(rs.getString("username"));
	                user.setPassword(rs.getString("password"));
	                user.setRealname(rs.getString("realname"));
	                return user;
	            }
	        }catch (SQLException e){
	            e.printStackTrace();
	        }finally {
	            DBUtils.close(conn,ps,rs);
	        }
		return null;
	}

	@Override
	public boolean findUserByName(String username) {
		// TODO Auto-generated method stub
		 try{
	            conn=DBUtils.getConn();
	            String sql="SELECT * FROM user WHERE username=?";
	            ps=conn.prepareStatement(sql);
	            ps.setString(1,username);
	            rs=ps.executeQuery();
	            if (rs.next()){
	                return true;
	            }
	        }catch (SQLException e){
	            e.printStackTrace();
	        }finally {
	            DBUtils.close(conn,ps,rs);
	        }
		return false;
	}

	@Override
	public boolean insertBill(Bill bill) {
		// TODO Auto-generated method stub
		try {
        	conn=DBUtils.getConn();
    		String sql = "INSERT INTO bill (payer,type,remarks,money,time) VALUES (?,?,?,?,?)";
				ps=conn.prepareStatement(sql);
				ps.setInt(1,bill.getPayer());
		        ps.setString(2,bill.getType());
		        ps.setString(3,bill.getRemarks());
		        ps.setFloat(4,bill.getMoney());
		        ps.setDate(5, DateUtils.strToDate(bill.getTime()));
		        int row=ps.executeUpdate();
		        if (row>0){
		            return true; 
		        }
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}finally {
            DBUtils.close(conn,ps,rs);
        }
		return false;
	}

	@Override
	public List<Bill> getAllBill() {
		// TODO Auto-generated method stub
		List<Bill> list=new ArrayList<Bill>();
		// TODO Auto-generated method stub
		try {
            conn=DBUtils.getConn();
            String sql="SELECT * FROM bill";
            ps=conn.prepareStatement(sql);
            rs=ps.executeQuery();
            while (rs.next()){
                Bill bill=new Bill();
                bill.setId(rs.getInt("id"));
                bill.setPayer(rs.getInt("payer"));
                bill.setType(rs.getString("type"));
                bill.setRemarks(rs.getString("remarks"));
                bill.setMoney(rs.getFloat("money"));
                bill.setTime(rs.getDate("time").toString());
                list.add(bill);
            }
            return list;
        }catch (SQLException e){
            e.printStackTrace();
        }finally {
            DBUtils.close(conn,ps,rs);
        }
		return null;
	}

	@Override
	public List<Bill> getBillByUserId(int id) {
		List<Bill> list=new ArrayList<Bill>();
		// TODO Auto-generated method stub
		try {
            conn=DBUtils.getConn();
            String sql="SELECT * FROM bill WHERE payer=?";
            ps=conn.prepareStatement(sql);
            ps.setInt(1,id);
            rs=ps.executeQuery();
            while (rs.next()){
                Bill bill=new Bill();
                bill.setId(rs.getInt("id"));
                bill.setPayer(rs.getInt("payer"));
                bill.setType(rs.getString("type"));
                bill.setRemarks(rs.getString("remarks"));
                bill.setMoney(rs.getFloat("money"));
                bill.setTime(rs.getDate("time").toString());
                list.add(bill);
            }
            return list;
        }catch (SQLException e){
            e.printStackTrace();
        }finally {
            DBUtils.close(conn,ps,rs);
        }
		return null;
	}

	@Override
	public String findUserRealNameById(int id) {
		// TODO Auto-generated method stub
		try{
            conn=DBUtils.getConn();
            String sql="SELECT realname FROM user WHERE id=?";
            ps=conn.prepareStatement(sql);
            ps.setInt(1,id);
            rs=ps.executeQuery();
            if (rs.next()){
                return rs.getString("realname");
            }
        }catch (SQLException e){
            e.printStackTrace();
        }finally {
            DBUtils.close(conn,ps,rs);
        }
		return null;
	}


}

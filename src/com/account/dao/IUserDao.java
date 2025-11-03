package com.account.dao;

import java.util.List;

import com.account.domain.Bill;
import com.account.domain.User;

public interface IUserDao {
	
	//用户注册
	boolean Register(String username,String password,String realname);
	
	//用户登录
	User Login(String username,String password);
	
	//通过用户名查询用户
    boolean findUserByName(String username);
    
    //通过id查找用户姓名
    String findUserRealNameById(int id);
    
    //插入账单信息
    boolean insertBill(Bill bill);
    
    //获取全部账单信息
    List<Bill> getAllBill();
    
    //获取某个用户的账单信息
    List<Bill> getBillByUserId(int id);

}

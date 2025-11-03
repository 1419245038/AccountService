package com.account.service;

import com.account.dao.IUserDao;
import com.account.dao.impl.UserDaoImpl;
import com.account.domain.User;

public class UserService {
	
	//实例化dao
	IUserDao dao=new UserDaoImpl();
	
	/**
	 * 类实例
	 */
	private static final UserService instance = new UserService();
	
	/**
	 * 取得实例
	 * 
	 * @return 实例对象
	 */
	public static UserService getInstance() {
		return instance;
	}

	/**
	 * 构造方法
	 */
	private UserService() {
	}
	
	//用户注册
	public boolean register(User user){
		if(dao.Register(user.getUsername(), user.getPassword(), user.getRealname())){
			return true;
		}
		return false;
	}
	
	//用户登录
	public User login(String username,String password){
		return dao.Login(username, password);
	}
	
	//通过用户名查找用户
	public boolean finduserbyname(String username){
		return dao.findUserByName(username);
	}
	
	//通过id查找用户姓名
	public String finduserrealnamebyid(int id){
		String realname=dao.findUserRealNameById(id);
		if(realname!=null){
			return realname;
		}
		return null;
	}

}

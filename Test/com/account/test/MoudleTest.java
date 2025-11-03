package com.account.test;

import java.sql.Connection;

import org.junit.Test;

import com.account.dao.IUserDao;
import com.account.dao.impl.UserDaoImpl;
import com.account.domain.User;
import com.account.service.UserService;
import com.account.utils.DBUtils;
import com.account.utils.MD5Util;

public class MoudleTest {

	@Test
	public void testGetConn() {
		Connection conn = DBUtils.getConn();
		System.out.println(conn);
	}
	
	@Test
	public void getMd5String(){
		System.out.println(MD5Util.getMD5("hello world"));
	}
	
	@Test
	public void register(){
		User user=new User();
		user.setUsername("13664625092");
		user.setPassword("125478993");
		user.setRealname("¿œ ø∫Ω");
		
		UserService service=UserService.getInstance();
		System.out.println(service.register(user));
	}
	
	@Test
	public void login(){
		UserService service=UserService.getInstance();
		User user=new User();
		user=service.login("13664625092","125478993");
		if(user!=null){
			System.out.println("yes");
			System.out.println(user.toString());
		}else{
			System.out.println("erro");
		}
	}
	
	@Test
	public void finduserrealname(){
		IUserDao dao=new UserDaoImpl();
		System.out.println(dao.findUserRealNameById(0));
	}

}

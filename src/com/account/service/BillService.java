package com.account.service;

import java.util.ArrayList;
import java.util.List;

import com.account.dao.IUserDao;
import com.account.dao.impl.UserDaoImpl;
import com.account.domain.Bill;

public class BillService {
	
	//实例化dao
	IUserDao dao=new UserDaoImpl();
	
	//账单信息的集合
	List<Bill> list=new ArrayList<Bill>();
	
	/**
	 * 类实例
	 */
	private static final BillService instance = new BillService();
	
	/**
	 * 取得实例
	 * 
	 * @return 实例对象
	 */
	public static BillService getInstance() {
		return instance;
	}

	/**
	 * 构造方法
	 */
	private BillService() {
	}
	
	//插入账单
	public boolean insertBill(Bill bill){
		if(dao.insertBill(bill)){
			return true;
		}
		return false;
	}
	
	//获取全部账单
	public List<Bill> getAllBill(){
		list=dao.getAllBill();
		if(list!=null){
			return list;
		}
		return null;
	}
	
	//获取某个用户的账单信息
	public List<Bill> getbillbyuserid(int id){
		list=dao.getBillByUserId(id);
		if(list!=null){
			return list;
		}
		return null;
	}

}

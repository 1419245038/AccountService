package com.account.domain;

import java.util.List;

public class Code {
	
	public static final int REGISTER_SUCCESSFUL=100;
	public static final int REGISTER_FAIL=300;
	public static final int USER_ALERADY_EXISTS=301;
	public static final int USER_UNEXISTS=401;
	public static final int LOGIN_SUCCESSFUL=200;
	public static final int LOGIN_FAIL=400;
	public static final int PASSWORD_ERRO=402;
	public static final int SERVICE_ERRO=500;
	public static final int INSERT_FAIL=604;
	public static final int INSERT_SUCCESSFUL=600;
	public static final int SELECT_SUCCESSFUL=700;
	public static final int SELECT_FAIL=704;
	
	
	private int resultCode;
	
	private String msg;
	
	private User user;
	
	private List<Bill> billList;

	public List<Bill> getBillList() {
		return billList;
	}

	public void setBillList(List<Bill> billList) {
		this.billList = billList;
	}

	public int getResultCode() {
		return resultCode;
	}

	public void setResultCode(int resultCode) {
		this.resultCode = resultCode;
	}

	public String getMsg() {
		return msg;
	}

	public void setMsg(String msg) {
		this.msg = msg;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

}

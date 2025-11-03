package com.account.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.account.domain.Bill;
import com.account.domain.Code;
import com.account.service.BillService;
import com.account.utils.TextUtils;

import net.sf.json.JSONObject;
import net.sf.json.JsonConfig;
import net.sf.json.util.PropertyFilter;

public class InsertBillServlet extends HttpServlet {

	
	public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
			doPost(request, response);
	}

	
	public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("utf-8");
		response.setContentType("text/json;charset=UTF-8");
		response.setCharacterEncoding("utf-8");
		PrintWriter out = response.getWriter();
		
		String payer=request.getParameter("payer");
		String type=request.getParameter("type");
		String remarks=request.getParameter("remarks");
		String money=request.getParameter("money");
		String time=request.getParameter("time");
		
		System.out.println(payer+" "+type+" "+remarks+" "+money+" "+time);
		
		
		Code code=new Code();
		
		JsonConfig jsonConfig = new JsonConfig();

		PropertyFilter filter = new PropertyFilter() {
			public boolean apply(Object object, String fieldName, Object fieldValue) {
				return null == fieldValue;
			}
		};
		jsonConfig.setJsonPropertyFilter(filter);
		
		if(!TextUtils.isEmpty(payer)&&!TextUtils.isEmpty(type)&&!TextUtils.isEmpty(remarks)&&!TextUtils.isEmpty(money)&&!TextUtils.isEmpty(time)){
			BillService billservice=BillService.getInstance();
			
			Bill bill=new Bill();
			bill.setPayer(Integer.valueOf(payer));
			bill.setType(type);
			bill.setRemarks(remarks);
			bill.setMoney(Float.parseFloat(money));
			bill.setTime(time);
			
			if(billservice.insertBill(bill)){
				//插入成功
				code.setResultCode(Code.INSERT_SUCCESSFUL);
				code.setMsg("插入成功!");
				out.println(JSONObject.fromObject(code,jsonConfig).toString());
			}else{
				//插入失败
				code.setResultCode(Code.INSERT_FAIL);
				code.setMsg("插入失败,服务器异常!");
				out.println(JSONObject.fromObject(code,jsonConfig).toString());
			}
		}else{
			code.setResultCode(Code.INSERT_FAIL);
			code.setMsg("所有参数均不能为空!");
			out.println(JSONObject.fromObject(code,jsonConfig).toString());
		}
		
		
		
		out.flush();
		out.close();
	}

}

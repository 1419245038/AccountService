package com.account.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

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

public class FindUserBillById extends HttpServlet {
	
	

	
	public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doPost(request, response);
	}

	
	public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("utf-8");
		response.setContentType("text/json;charset=UTF-8");
		response.setCharacterEncoding("utf-8");
		PrintWriter out = response.getWriter();
		
		JsonConfig jsonConfig = new JsonConfig();

		PropertyFilter filter = new PropertyFilter() {
			public boolean apply(Object object, String fieldName, Object fieldValue) {
				return null == fieldValue;
			}
		};
		jsonConfig.setJsonPropertyFilter(filter);
		
		String user_id=request.getParameter("id");
		
		Code code=new Code();
		BillService billservice=BillService.getInstance();
		
		if(!TextUtils.isEmpty(user_id)){
			List<Bill> list=billservice.getbillbyuserid(Integer.valueOf(user_id));
			if(list.size()!=0){
				code.setResultCode(Code.SELECT_SUCCESSFUL);
				code.setMsg("查询成功!");
				code.setBillList(list);
				out.println(JSONObject.fromObject(code, jsonConfig).toString());
			}else{
				code.setResultCode(Code.SELECT_FAIL);
				code.setMsg("账单为空!");
				out.println(JSONObject.fromObject(code, jsonConfig).toString());
			}
		}else{
			code.setResultCode(Code.SELECT_FAIL);
			code.setMsg("id不能为空!");
			out.println(JSONObject.fromObject(code, jsonConfig).toString());
		}
		
		out.flush();
		out.close();
	}

}

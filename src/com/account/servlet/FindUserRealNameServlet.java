package com.account.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.account.domain.Code;
import com.account.domain.User;
import com.account.service.UserService;
import com.account.utils.TextUtils;

import net.sf.json.JSONObject;
import net.sf.json.JsonConfig;
import net.sf.json.util.PropertyFilter;

public class FindUserRealNameServlet extends HttpServlet {

	public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		doPost(request, response);
	}

	public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("utf-8");
		response.setContentType("text/json;charset=UTF-8");
		response.setCharacterEncoding("utf-8");
		PrintWriter out = response.getWriter();

		String user_id = request.getParameter("id");

		UserService userservice = UserService.getInstance();
		Code code = new Code();

		JsonConfig jsonConfig = new JsonConfig();

		PropertyFilter filter = new PropertyFilter() {
			public boolean apply(Object object, String fieldName, Object fieldValue) {
				return null == fieldValue;
			}
		};
		jsonConfig.setJsonPropertyFilter(filter);
		
		if(!TextUtils.isEmpty(user_id)){

		String realname = userservice.finduserrealnamebyid(Integer.valueOf(user_id));
		if (!TextUtils.isEmpty(realname)) {
			User user=new User();
			user.setRealname(realname);
			code.setResultCode(Code.SELECT_SUCCESSFUL);
			code.setMsg("查询成功!");
			code.setUser(user);
			out.println(JSONObject.fromObject(code, jsonConfig).toString());
		}else{
			code.setResultCode(Code.SELECT_FAIL);
			code.setMsg("查询失败!");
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

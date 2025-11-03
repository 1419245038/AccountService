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
import com.account.utils.MD5Util;
import com.account.utils.TextUtils;

import net.sf.json.JSONObject;
import net.sf.json.JsonConfig;
import net.sf.json.util.PropertyFilter;

public class LoginServlet extends HttpServlet {

	public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doPost(request, response);
	}

	public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		request.setCharacterEncoding("utf-8");
		response.setContentType("text/json;charset=UTF-8");
		response.setCharacterEncoding("utf-8");
		PrintWriter out = response.getWriter();

		String username = request.getParameter("username");
		String password = request.getParameter("password");
		
		Code code=new Code();
		
		JsonConfig jsonConfig = new JsonConfig();

		PropertyFilter filter = new PropertyFilter() {
			public boolean apply(Object object, String fieldName, Object fieldValue) {
				return null == fieldValue;
			}
		};
		jsonConfig.setJsonPropertyFilter(filter);

		if (!TextUtils.isEmpty(username) && !TextUtils.isEmpty(password)) {
			User user = new User();
			UserService service = UserService.getInstance();
			if (service.finduserbyname(username)) {
				user = service.login(username, MD5Util.getMD5(password));
				if (user != null) {
					// 登录成功
					code.setResultCode(Code.LOGIN_SUCCESSFUL);
					code.setMsg("登录成功!");
					code.setUser(user);
					code.setBillList(null);
					out.println(JSONObject.fromObject(code,jsonConfig).toString());
				} else {
					// 登录失败
					code.setResultCode(Code.PASSWORD_ERRO);
					code.setMsg("登录失败,密码错误!");
					code.setBillList(null);
					out.println(JSONObject.fromObject(code,jsonConfig).toString());
				}
			} else {
				//用户不存在
				code.setResultCode(Code.USER_UNEXISTS);
				code.setMsg("登录失败,用户不存在!");
				code.setBillList(null);
				out.println(JSONObject.fromObject(code,jsonConfig).toString());
			}
		} else {
			code.setResultCode(Code.LOGIN_FAIL);
			code.setMsg("所有参数均不能为空!");
			code.setBillList(null);
			out.println(JSONObject.fromObject(code,jsonConfig).toString());
		}

		out.flush();
		out.close();
	}

}

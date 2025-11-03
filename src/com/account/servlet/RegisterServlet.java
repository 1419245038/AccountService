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

public class RegisterServlet extends HttpServlet {

	public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doPost(request, response);
	}

	public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("utf-8");
		response.setContentType("text/json;charset=UTF-8");
		response.setCharacterEncoding("utf-8");

		String username = request.getParameter("username");
		String password = request.getParameter("password");
		String realname = request.getParameter("realname");
		PrintWriter out = response.getWriter();

		Code code = new Code();
		JsonConfig jsonConfig = new JsonConfig();

		PropertyFilter filter = new PropertyFilter() {
			public boolean apply(Object object, String fieldName, Object fieldValue) {
				return null == fieldValue;
			}
		};
		jsonConfig.setJsonPropertyFilter(filter);

		if (!TextUtils.isEmpty(username) && !TextUtils.isEmpty(password) && !TextUtils.isEmpty(realname)) {
			User user = new User();
			user.setUsername(username);
			user.setPassword(MD5Util.getMD5(password));
			user.setRealname(realname);

			UserService service = UserService.getInstance();
			if (!service.finduserbyname(username)) {

				if (service.register(user)) {
					// 注册成功
					code.setResultCode(Code.REGISTER_SUCCESSFUL);
					code.setMsg("注册成功!");
					out.println(JSONObject.fromObject(code,jsonConfig).toString());
				} else {
					// 注册失败
					code.setResultCode(Code.SERVICE_ERRO);
					code.setMsg("注册失败,服务器异常!");
					out.println(JSONObject.fromObject(code,jsonConfig).toString());
				}
			} else {
				// 用户已存在
				code.setResultCode(Code.USER_ALERADY_EXISTS);
				code.setMsg("用户已存在,不能重复注册!");
				out.println(JSONObject.fromObject(code,jsonConfig).toString());
			}
		} else {
			code.setResultCode(Code.REGISTER_FAIL);
			code.setMsg("所有信息均不能为空!");
			out.println(JSONObject.fromObject(code,jsonConfig).toString());
		}

		out.flush();
		out.close();
	}

}

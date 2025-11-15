package controller;

import dao.emp_dao;
import dao.impl.emp_daoimpl;
import dto.emp_dto;
import service.imp.emp_serviceimp;
import service.emp_service;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
@WebServlet("/hello")
public class emp_servlet extends HttpServlet {
   private emp_service emp_service = new emp_serviceimp();
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // 处理 GET 请求，可以返回一个简单页面
        resp.setContentType("text/html;charset=UTF-8");
        PrintWriter out = resp.getWriter();
        out.println("<h1>Hello 页面</h1>");
        out.println("<a href='/'>返回首页</a>");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
//        // 设置请求和响应的字符编码
//        req.setCharacterEncoding("UTF-8");
//        resp.setContentType("text/html;charset=UTF-8");

        // 获取表单参数
        String employee_id = req.getParameter("employee_id");
        emp_dto emp_dto = emp_service.select_emp(employee_id);
        if (emp_dto.getMsg() == null){
            req.setAttribute("emp_error", "查无此人");
            req.getRequestDispatcher("").forward(req, resp);
        }else{
            req.setAttribute("emp_dto", emp_dto);
            req.setAttribute("emp_success", "查询成功");
            req.getRequestDispatcher("").forward(req, resp);
        }

    }
}

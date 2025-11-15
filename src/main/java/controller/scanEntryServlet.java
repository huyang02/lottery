package controller;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/scanEntry")
//验证和收集奖品信息
public class scanEntryServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String username = request.getParameter("username");
        String department = request.getParameter("department");
        String company = request.getParameter("company");

        // 简单验证
        if (username == null || department == null || company == null) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "二维码数据不完整");
            return;
        }

        // 存到 Session
        HttpSession session = request.getSession();
        session.setAttribute("username", username);
        session.setAttribute("department", department);
        session.setAttribute("company", company);

        // 转发到注册页面
        request.getRequestDispatcher("/register.html").forward(request, response);
    }
}

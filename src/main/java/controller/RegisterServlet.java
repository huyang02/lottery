package controller;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/registerUser")
public class RegisterServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        String phone = request.getParameter("phone");
        String code = request.getParameter("code");

        // 存 Session（验证码可以不存）
        HttpSession session = request.getSession();
        session.setAttribute("mobilePhone", phone);

        response.setStatus(HttpServletResponse.SC_OK);
    }
}


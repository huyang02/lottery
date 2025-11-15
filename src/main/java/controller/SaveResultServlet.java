package controller;

import service.RandomClientService;
import service.imp.RandomClientServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/saveResult")
public class SaveResultServlet extends HttpServlet {
//集合用户信息储存
    private RandomClientService service = new RandomClientServiceImpl();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("utf-8");
        HttpSession session = req.getSession();

        String username = (String) session.getAttribute("username");
        String department = (String) session.getAttribute("department");
        String company = (String) session.getAttribute("company");
        String mobilePhone = (String) session.getAttribute("mobilePhone");
        if (mobilePhone == null || mobilePhone.trim().isEmpty()) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            resp.getWriter().write("{\"success\":false, \"message\":\"电话号码不存在\"}");
            return;
        }
        int priceLevel = Integer.parseInt(req.getParameter("level"));
        String item = req.getParameter("item");
        item = java.net.URLDecoder.decode(item, "UTF-8");
        // 走 Service 保存
        service.saveClient(username, department, company, mobilePhone, priceLevel, item);

        resp.setStatus(HttpServletResponse.SC_OK);
    }
}

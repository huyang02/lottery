package controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import pojo.lotterysetting;
import service.imp.lotterysettingServiceImpl;
import service.lotterysettingService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
// 获取奖项配置，处理抽奖转盘
@WebServlet("/lotterysettingServlet")
public class lotterysettingServlet extends HttpServlet {
    private lotterysettingService service = new lotterysettingServiceImpl();

    // 用于存储当前活动配置ID的静态变量
    private static int activeSettingId = 1;

    @Override
    public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        this.doPost(request, response);
    }

    @Override
    public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // 设置响应内容类型为JSON
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        // 尝试读取请求体中的action参数
        String action = null;
        String requestBody = request.getReader().lines().reduce("", (acc, line) -> acc + line);

        if (!requestBody.isEmpty()) {
            try {
                ObjectMapper mapper = new ObjectMapper();
                Map<String, Object> requestData = mapper.readValue(requestBody, Map.class);
                action = (String) requestData.get("action");
            } catch (Exception e) {
                // 解析失败，保持action为null
            }
        }

        try {
            // 如果是"use"操作，处理设置当前活动配置
            if ("use".equals(action)) {
                String idParam = request.getParameter("id");
                int id = 1; // 默认值

                if (idParam != null && !idParam.isEmpty()) {
                    try {
                        id = Integer.parseInt(idParam);
                        // 设置当前活动配置ID
                        activeSettingId = id;
                    } catch (NumberFormatException e) {
                        // 如果转换失败，使用默认值
                        id = 1;
                    }
                }

                // 返回成功响应
                Map<String, Object> result = new HashMap<>();
                result.put("success", true);
                result.put("message", "配置 ID: " + id + " 已成功设为当前活动配置");

                ObjectMapper mapper = new ObjectMapper();
                mapper.writeValue(response.getWriter(), result);
                return;
            }

            // 默认行为：获取并返回当前活动的配置
            // 获取lotterysetting对象（使用当前活动配置ID）
            lotterysetting setting = service.get_lotterysetting(activeSettingId);

            // 使用Jackson将对象转换为JSON并输出
            ObjectMapper mapper = new ObjectMapper();
            mapper.writeValue(response.getWriter(), setting);
        } catch (Exception e) {
            // 错误处理
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            response.getWriter().write("{\"error\":\"操作失败: " + e.getMessage() + "\"}");
        }
    }
    public static int getActiveSettingId() {
        return activeSettingId;
    }

}

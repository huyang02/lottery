package controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import pojo.lotterysetting;
import service.configService;
import service.imp.configServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
//怎删改查
@WebServlet("/configServlet")
public class configServlet extends HttpServlet {
    private configService configService = new configServiceImpl();

    @Override
    public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // 设置响应内容类型为JSON
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        request.setCharacterEncoding("UTF-8");
        try {
            List<lotterysetting> configList = configService.get_config();

            // 创建返回对象，符合前端期望的 { "List": [...] } 格式
            Map<String, Object> result = new HashMap<>();
            result.put("List", configList);

            // 使用Jackson将对象转换为JSON并输出
            ObjectMapper mapper = new ObjectMapper();
            mapper.writeValue(response.getWriter(), result);
        } catch (Exception e) {
            // 错误处理
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            response.getWriter().write("{\"error\":\"获取配置列表失败: " + e.getMessage() + "\"}");
        }
    }

    @Override
    public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // 设置响应内容类型为JSON
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        request.setCharacterEncoding("UTF-8");

        try {
            // 读取请求体中的JSON数据
            StringBuilder sb = new StringBuilder();
            String line;
            while ((line = request.getReader().readLine()) != null) {
                sb.append(line);
            }

            // 解析JSON数据
            ObjectMapper mapper = new ObjectMapper();
            Map<String, Object> requestData = mapper.readValue(sb.toString(), Map.class);

            // 创建lotterysetting对象并设置属性
            lotterysetting setting = new lotterysetting();

            // 设置各个奖品属性
            setting.setLevel1((String) requestData.get("level1"));
            setting.setItem1((String) requestData.get("item1"));
            setting.setWeight1(getIntegerValue(requestData.get("weight1")));
            setting.setActualWeight1(getIntegerValue(requestData.get("actualWeight1")));

            setting.setLevel2((String) requestData.get("level2"));
            setting.setItem2((String) requestData.get("item2"));
            setting.setWeight2(getIntegerValue(requestData.get("weight2")));
            setting.setActualWeight2(getIntegerValue(requestData.get("actualWeight2")));

            setting.setLevel3((String) requestData.get("level3"));
            setting.setItem3((String) requestData.get("item3"));
            setting.setWeight3(getIntegerValue(requestData.get("weight3")));
            setting.setActualWeight3(getIntegerValue(requestData.get("actualWeight3")));

            setting.setLevel4((String) requestData.get("level4"));
            setting.setItem4((String) requestData.get("item4"));
            setting.setWeight4(getIntegerValue(requestData.get("weight4")));
            setting.setActualWeight4(getIntegerValue(requestData.get("actualWeight4")));

            setting.setLevel5((String) requestData.get("level5"));
            setting.setItem5((String) requestData.get("item5"));
            setting.setWeight5(getIntegerValue(requestData.get("weight5")));
            setting.setActualWeight5(getIntegerValue(requestData.get("actualWeight5")));

            setting.setLevel6((String) requestData.get("level6"));
            setting.setItem6((String) requestData.get("item6"));
            setting.setWeight6(getIntegerValue(requestData.get("weight6")));
            setting.setActualWeight6(getIntegerValue(requestData.get("actualWeight6")));

            setting.setLevel7((String) requestData.get("level7"));
            setting.setItem7((String) requestData.get("item7"));
            setting.setWeight7(getIntegerValue(requestData.get("weight7")));
            setting.setActualWeight7(getIntegerValue(requestData.get("actualWeight7")));

            setting.setLevel8((String) requestData.get("level8"));
            setting.setItem8((String) requestData.get("item8"));
            setting.setWeight8(getIntegerValue(requestData.get("weight8")));
            setting.setActualWeight8(getIntegerValue(requestData.get("actualWeight8")));

            setting.setNote((String) requestData.get("note"));

            // 保存配置并获取新生成的ID
            int newId = configService.add_config(setting);

            // 返回成功响应，包含新创建的配置ID
            Map<String, Object> result = new HashMap<>();
            result.put("success", true);
            result.put("message", "配置保存成功");
            result.put("id", newId);

            mapper.writeValue(response.getWriter(), result);
        } catch (Exception e) {
            // 错误处理
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            response.getWriter().write("{\"error\":\"保存配置失败: " + e.getMessage() + "\"}");
        }
    }

    @Override
    protected void doDelete(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // 设置响应内容类型为JSON
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        request.setCharacterEncoding("UTF-8");
        try {
            // 从请求参数中获取ID
            String idParam = request.getParameter("id");
            if (idParam != null && !idParam.isEmpty()) {
                int id = Integer.parseInt(idParam);

                // 删除配置
                configService.delete_config(id);

                // 返回成功响应
                response.getWriter().write("{\"success\": true, \"message\": \"配置删除成功\"}");
            } else {
                response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                response.getWriter().write("{\"error\":\"缺少配置ID参数\"}");
            }
        } catch (Exception e) {
            // 错误处理
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            response.getWriter().write("{\"error\":\"删除配置失败: " + e.getMessage() + "\"}");
        }
    }
    private Integer getIntegerValue(Object value) {
        if (value == null) {
            return 0;
        }

        if (value instanceof Integer) {
            return (Integer) value;
        }

        if (value instanceof String) {
            try {
                return Integer.parseInt((String) value);
            } catch (NumberFormatException e) {
                return 0;
            }
        }

        if (value instanceof Number) {
            return ((Number) value).intValue();
        }

        return 0;
    }
}

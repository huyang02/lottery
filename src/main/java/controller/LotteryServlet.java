package controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import dto.DrawResult;
import pojo.lotterysetting;
import service.drawLotteryService;
import service.imp.drawLotteryServiceImpl;
import service.imp.lotterysettingServiceImpl;
import service.lotterysettingService;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/lottery")
public class LotteryServlet extends HttpServlet {
    private drawLotteryService service = new drawLotteryServiceImpl();
    private lotterysettingService settingService = new lotterysettingServiceImpl();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("application/json;charset=UTF-8");
        ObjectMapper mapper = new ObjectMapper();

        try {
            //从 Session 获取手机号
            HttpSession session = request.getSession();
            String mobilePhoneStr = (String) session.getAttribute("mobilePhone");
            if (mobilePhoneStr == null || mobilePhoneStr.trim().isEmpty()) {
                mapper.writeValue(response.getWriter(), new Response(false, "用户未登录或手机号缺失", null, 0));
                return;
            }

            // 获取当前活动配置 ID
            int activeConfigId = lotterysettingServlet.getActiveSettingId(); // 建议给 lotterysettingServlet 增加静态 getter
            lotterysetting setting = settingService.get_lotterysetting(activeConfigId);

            //  执行抽奖
            DrawResult result = service.drawLottery(mobilePhoneStr, setting); // 注意 drawLottery 现在接受 String 手机号
            if (result == null) {
                mapper.writeValue(response.getWriter(), new Response(false, "您已经抽过奖了", null, 0));
            } else {
                mapper.writeValue(response.getWriter(), new Response(true, "抽奖成功", result.getItem(), result.getLevel()));
            }
        } catch (Exception e) {
            e.printStackTrace();
            mapper.writeValue(response.getWriter(), new Response(false, "抽奖失败：" + e.getMessage(), null, 0));
        }
    }

    private static class Response {
        public boolean success;
        public String msg;
        public String prize;
        public int level;

        public Response(boolean success, String msg, String prize, int level) {
            this.success = success;
            this.msg = msg;
            this.prize = prize;
            this.level = level;
        }
    }
}

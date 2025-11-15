package service.imp;

import dao.LotteryDao;
import dao.impl.LotteryDaoImpl;
import dto.DrawResult;
import dto.Prize;
import pojo.lotterysetting;
import service.drawLotteryService;

import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class drawLotteryServiceImpl implements drawLotteryService {
    private LotteryDao dao=new LotteryDaoImpl();
    @Override
    public DrawResult drawLottery(String mobilePhone, lotterysetting setting) {
        if (dao.hasUserDrawn(mobilePhone)) {
            return null; // 已抽过
        }

        List<Prize> validPrizes = new ArrayList<>();
        try {
            for (int i = 1; i <= 8; i++) {
                String item = (String) setting.getClass().getMethod("getItem" + i).invoke(setting);

                Object actualWeightObj = setting.getClass().getMethod("getActualWeight" + i).invoke(setting);
                Integer actualWeight = actualWeightObj != null ? Integer.parseInt(actualWeightObj.toString()) : null;

                Object levelObj = setting.getClass().getMethod("getLevel" + i).invoke(setting);
                Integer level = levelObj != null ? Integer.parseInt(levelObj.toString()) : null;

                if (item != null && !item.trim().isEmpty() && actualWeight != null && actualWeight > 0) {
                    validPrizes.add(new Prize(item, actualWeight, level));
                }
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        if (validPrizes.isEmpty()) throw new RuntimeException("没有有效奖品");

        // 权重随机
        int totalWeight = validPrizes.stream().mapToInt(Prize::getWeight).sum();
        int rand = new Random().nextInt(totalWeight);
        int sum = 0;
        Prize winner = validPrizes.get(0);
        for (Prize p : validPrizes) {
            sum += p.getWeight();
            if (rand < sum) {
                winner = p;
                break;
            }
        }

        return new DrawResult(winner.getItem(), winner.getLevel());
    }

}

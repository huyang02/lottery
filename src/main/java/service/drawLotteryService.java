package service;

import dto.DrawResult;
import pojo.lotterysetting;

public interface drawLotteryService {
    public DrawResult drawLottery(String mobilePhone, lotterysetting setting);
}

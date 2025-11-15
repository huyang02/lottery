package service.imp;

import dao.impl.lotterysettingDaoImpl;
import dao.lotterysettingDao;
import pojo.lotterysetting;
import service.lotterysettingService;

public class lotterysettingServiceImpl implements lotterysettingService {
    private lotterysettingDao lotterysettingDao=new lotterysettingDaoImpl() ;
    @Override
    public lotterysetting get_lotterysetting(Integer ID) {
        return lotterysettingDao.get_lotterysetting(ID);
    }
}

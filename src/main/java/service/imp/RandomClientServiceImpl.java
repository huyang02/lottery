package service.imp;

import dao.RandomClientDao;
import dao.impl.RandomClientDaoImpl;
import pojo.randomclient;
import service.RandomClientService;

import java.util.Date;

public class RandomClientServiceImpl implements RandomClientService {
    private RandomClientDao dao = new RandomClientDaoImpl();
@Override
    public void saveClient(String username, String department, String company,
                           String mobilePhone, int priceLevel, String item) {

        randomclient client = new randomclient();
        client.setUsername(username);
        client.setDepartment(department);
        client.setCompany(company);
        client.setMobilePhone(mobilePhone);
        client.setPriceLevel(priceLevel);
        client.setItem(item);
        client.setCreateTime(new Date());

        dao.save(client);
    }
}

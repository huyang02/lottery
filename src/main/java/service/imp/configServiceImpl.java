package service.imp;

import dao.impl.configDaoImpl;
import pojo.lotterysetting;
import service.configService;

import java.util.List;

public class configServiceImpl implements configService {
  private configDaoImpl configDao = new configDaoImpl();
    @Override
    public List<lotterysetting> get_config()
    {
        return configDao.get_config();
    }
    @Override
    public int add_config(lotterysetting setting)
    {
       return configDao.add_config(setting);
    }
    @Override
    public void delete_config(int id)
      {
        configDao.delete_config(id);
    }
}

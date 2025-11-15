package service;

import pojo.lotterysetting;

import java.util.List;

public interface configService {
    public List<lotterysetting> get_config();
    public int add_config(lotterysetting setting);
    public void delete_config(int id);
}

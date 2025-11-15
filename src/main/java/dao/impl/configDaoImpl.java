package dao.impl;


import dao.configDao;
import pojo.lotterysetting;
import util.JDBCutil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class configDaoImpl implements configDao {
    @Override
    public List<lotterysetting> get_config() {
        Connection conn = null;
        PreparedStatement st = null;
        ResultSet rs = null;
        List<lotterysetting> configList = new ArrayList<>();

        try {
            conn = JDBCutil.getConnection();
            // 查询所有抽奖设置，按ID倒序排列，最新的在前
            String sql = "select * from lotterysetting order by ID desc";
            st = conn.prepareStatement(sql);
            rs = st.executeQuery();

            // 遍历结果集，将每条记录转换为对象并添加到集合
            while (rs.next()) {
                lotterysetting setting = new lotterysetting(
                        rs.getInt("ID"),
                        rs.getString("level1"),
                        rs.getString("item1"),
                        rs.getInt("weight1"),
                        rs.getInt("actualWeight1"),
                        rs.getString("level2"),
                        rs.getString("item2"),
                        rs.getInt("weight2"),
                        rs.getInt("actualWeight2"),
                        rs.getString("level3"),
                        rs.getString("item3"),
                        rs.getInt("weight3"),
                        rs.getInt("actualWeight3"),
                        rs.getString("level4"),
                        rs.getString("item4"),
                        rs.getInt("weight4"),
                        rs.getInt("actualWeight4"),
                        rs.getString("level5"),
                        rs.getString("item5"),
                        rs.getInt("weight5"),
                        rs.getInt("actualWeight5"),
                        rs.getString("level6"),
                        rs.getString("item6"),
                        rs.getInt("weight6"),
                        rs.getInt("actualWeight6"),
                        rs.getString("level7"),
                        rs.getString("item7"),
                        rs.getInt("weight7"),
                        rs.getInt("actualWeight7"),
                        rs.getString("level8"),
                        rs.getString("item8"),
                        rs.getInt("weight8"),
                        rs.getInt("actualWeight8"),
                        rs.getString("note")
                );
                configList.add(setting);
            }
        } catch (Exception e) {
            throw new RuntimeException("查询所有抽奖设置信息失败", e);
        } finally {
            JDBCutil.close(conn, st, rs);
        }

        return configList;
    }
    @Override
    public int add_config(lotterysetting setting) {
        Connection conn = null;
        PreparedStatement st = null;
        ResultSet rs = null;
        int generatedId = -1; // 用于存储生成的自增ID

        try {
            conn = JDBCutil.getConnection();
            // 插入新的抽奖设置记录，指定返回生成的主键
            String sql = "insert into lotterysetting " +
                    "(level1, item1, weight1, actualWeight1, " +
                    "level2, item2, weight2, actualWeight2, " +
                    "level3, item3, weight3, actualWeight3, " +
                    "level4, item4, weight4, actualWeight4, " +
                    "level5, item5, weight5, actualWeight5, " +
                    "level6, item6, weight6, actualWeight6, " +
                    "level7, item7, weight7, actualWeight7, " +
                    "level8, item8, weight8, actualWeight8, note) " +
                    "values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, " +
                    "?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

            // 第二个参数指定需要返回自增主键
            st = conn.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS);

            // 设置参数（与之前相同）
            st.setString(1, setting.getLevel1());
            st.setString(2, setting.getItem1());
            st.setInt(3, setting.getWeight1());
            st.setInt(4, setting.getActualWeight1());

            st.setString(5, setting.getLevel2());
            st.setString(6, setting.getItem2());
            st.setInt(7, setting.getWeight2());
            st.setInt(8, setting.getActualWeight2());

            st.setString(9, setting.getLevel3());
            st.setString(10, setting.getItem3());
            st.setInt(11, setting.getWeight3());
            st.setInt(12, setting.getActualWeight3());

            st.setString(13, setting.getLevel4());
            st.setString(14, setting.getItem4());
            st.setInt(15, setting.getWeight4());
            st.setInt(16, setting.getActualWeight4());

            st.setString(17, setting.getLevel5());
            st.setString(18, setting.getItem5());
            st.setInt(19, setting.getWeight5());
            st.setInt(20, setting.getActualWeight5());

            st.setString(21, setting.getLevel6());
            st.setString(22, setting.getItem6());
            st.setInt(23, setting.getWeight6());
            st.setInt(24, setting.getActualWeight6());

            st.setString(25, setting.getLevel7());
            st.setString(26, setting.getItem7());
            st.setInt(27, setting.getWeight7());
            st.setInt(28, setting.getActualWeight7());

            st.setString(29, setting.getLevel8());
            st.setString(30, setting.getItem8());
            st.setInt(31, setting.getWeight8());
            st.setInt(32, setting.getActualWeight8());

            st.setString(33, setting.getNote());

            // 执行插入操作
            st.executeUpdate();

            // 获取生成的自增ID
            rs = st.getGeneratedKeys();
            if (rs.next()) {
                generatedId = rs.getInt(1); // 获取第一个生成的键（即ID）
            }

            // 可以将生成的ID设置回原对象（如果需要）
            setting.setID(generatedId);


        } catch (Exception e) {
            throw new RuntimeException("添加抽奖设置信息失败", e);
        } finally {
            JDBCutil.close(conn, st, rs); // 注意这里要关闭ResultSet
        }

        return generatedId; // 返回自增ID
    }

    @Override
    public void delete_config(int id) {
        Connection conn = null;
        PreparedStatement st = null;
        try {
            conn = JDBCutil.getConnection();
            // 根据ID删除抽奖设置
            String sql = "delete from lotterysetting where ID = ?";
            st = conn.prepareStatement(sql);
            st.setInt(1, id);

            st.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException("删除抽奖设置信息失败", e);
        } finally {
            JDBCutil.close(conn, st, null);
        }
    }

}

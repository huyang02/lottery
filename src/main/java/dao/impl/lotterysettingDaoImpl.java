package dao.impl;

import dao.lotterysettingDao;
import pojo.lotterysetting;
import util.JDBCutil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class lotterysettingDaoImpl implements lotterysettingDao {
    @Override
    public lotterysetting get_lotterysetting(Integer ID) {
        Connection conn = null;
        PreparedStatement st = null;
        ResultSet rs = null;
        lotterysetting lotterysetting = null;

        try {
            conn = JDBCutil.getConnection();
            String sql = "select * from lotterysetting where ID = ?";
            st = conn.prepareStatement(sql);
            st.setInt(1, ID);
            rs = st.executeQuery();

            if (rs.next()) {
                // 从结果集中提取数据并创建对象
                lotterysetting = new lotterysetting(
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
            }
        } catch (Exception e) {
            throw new RuntimeException("查询抽奖设置信息失败", e);
        } finally {
            JDBCutil.close(conn, st, rs);
        }

        return lotterysetting;
    }

}

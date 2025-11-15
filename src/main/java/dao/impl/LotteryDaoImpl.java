package dao.impl;

import dao.LotteryDao;
import util.JDBCutil;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class LotteryDaoImpl implements LotteryDao {
    //只抽一次
    @Override
    public boolean hasUserDrawn(String mobilePhone) {
        Connection conn = null;
        PreparedStatement st = null;
        try {
            conn = JDBCutil.getConnection();
            String sql = "SELECT COUNT(*) FROM randomclient WHERE mobilePhone=?";
            st = conn.prepareStatement(sql);
            st.setString(1, mobilePhone);
            ResultSet rs = st.executeQuery();
            if (rs.next()) {
                int count = rs.getInt(1);
                return count > 0;

        }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } catch (Exception e) {
            throw new RuntimeException(e);
        } finally {
            JDBCutil.close(conn, st, null);
        }
        return false;
    }
}

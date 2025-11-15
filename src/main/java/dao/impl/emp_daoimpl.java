package dao.impl;

import dao.emp_dao;
import pojo.employees;
import util.JDBCutil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class emp_daoimpl implements emp_dao {
    @Override
    public employees get_emp_by_id(String employee_id) {
        Connection conn = null;
        PreparedStatement st = null;
        ResultSet rs = null;
        employees emp = null;

        try {
            conn = JDBCutil.getConnection();
            String sql = "select * from employees where employee_id = ?";
            st = conn.prepareStatement(sql);
            st.setString(1, employee_id); // 设置查询参数
            rs = st.executeQuery();

            if (rs.next()) {
                // 从结果集中提取数据并创建employees对象
                emp = new employees(
                        rs.getString("employee_id"),
                        rs.getString("full_name"),
                        rs.getString("position"),
                        rs.getString("phone_number"),
                        rs.getInt("task_count"),
                        rs.getString("create_time"),
                        rs.getString("update_time")
                );
            }
        } catch (Exception e) {
            throw new RuntimeException("查询员工信息失败", e);
        } finally {
            JDBCutil.close(conn, st, rs);
        }

        return emp;
    }

//    public static void main(String[] args) {
//        System.out.println(new emp_daoimpl().get_emp_by_id("CS002"));
//    }
}

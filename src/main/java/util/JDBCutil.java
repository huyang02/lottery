package util;

import java.sql.Connection;
import java.sql.SQLException;

public class JDBCutil {
    public static String driver = "com.mysql.cj.jdbc.Driver";
    public static String url = "jdbc:mysql://localhost:3306/wxcar" +
            "?useUnicode=true&characterEncoding=utf8" +
            "&serverTimezone=Asia/Shanghai" +  // 明确指定时区为上海（中国）
            "&useSSL=false" +  // 开发环境建议关闭 SSL
            "&allowPublicKeyRetrieval=true";  // 允许客户端从服务器获取公钥
    public static String user = "root";
    public static String password = "your-database-password";
    public static Connection getConnection() throws Exception{
        try {
            Class.forName(driver);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
        return java.sql.DriverManager.getConnection(url, user, password);
    }
    public static void close(java.sql.Connection conn, java.sql.Statement st, java.sql.ResultSet rs){
        if(rs != null){
            try{
                rs.close();
            }catch(Exception e){
                e.printStackTrace();
            }
        }
        if(st != null){
            try{
                st.close();
            }catch(Exception e){
                e.printStackTrace();
            }
        }
        if(conn != null){
            try{
                conn.close();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public static void main(String[] args) {
        try {
            System.out.println(getConnection());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}

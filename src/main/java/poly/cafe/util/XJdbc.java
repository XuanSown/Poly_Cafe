package poly.cafe.util;



import java.sql.*;
import java.util.*;
import java.lang.reflect.*;

public class XJdbc {

    static String driver = "com.microsoft.sqlserver.jdbc.SQLServerDriver";
    static String dburl = "jdbc:sqlserver://localhost;database=PolyCafe;encrypt=true;trustServerCertificate=true;";
    static String username = "sa";
    static String password = "1903"; 

    static {
        try {
            Class.forName(driver);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    public static Connection openConnection() throws SQLException {
        return DriverManager.getConnection(dburl, username, password);
    }

    public static int executeUpdate(String sql, Object... args) {
        try (Connection conn = openConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            setParameters(stmt, args);
            return stmt.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static ResultSet executeQuery(String sql, Object... args) {
        try {
            Connection conn = openConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            setParameters(stmt, args);
            return stmt.executeQuery();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static <T> List<T> getBeanList(Class<T> type, String sql, Object... args) {
        try {
            List<T> list = new ArrayList<>();
            ResultSet rs = executeQuery(sql, args);
            ResultSetMetaData meta = rs.getMetaData();
            int columnCount = meta.getColumnCount();

            while (rs.next()) {
                T bean = type.getDeclaredConstructor().newInstance();
                for (int i = 1; i <= columnCount; i++) {
                    String column = meta.getColumnLabel(i);
                    Object value = rs.getObject(i);
                    try {
                        Field field = type.getDeclaredField(column);
                        field.setAccessible(true);
                        field.set(bean, value);
                    } catch (NoSuchFieldException e) {
                        // Bỏ qua nếu không có field tương ứng
                    }
                }
                list.add(bean);
            }
            rs.getStatement().getConnection().close();
            return list;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static <T> T getSingleBean(Class<T> type, String sql, Object... args) {
        List<T> list = getBeanList(type, sql, args);
        return list.isEmpty() ? null : list.get(0);
    }

    public static Object getValue(String sql, Object... args) {
        try {
            ResultSet rs = executeQuery(sql, args);
            if (rs.next()) {
                Object value = rs.getObject(1);
                rs.getStatement().getConnection().close();
                return value;
            }
            rs.getStatement().getConnection().close();
            return null;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private static void setParameters(PreparedStatement stmt, Object... args) throws SQLException {
        for (int i = 0; i < args.length; i++) {
            stmt.setObject(i + 1, args[i]);
        }
    }
}


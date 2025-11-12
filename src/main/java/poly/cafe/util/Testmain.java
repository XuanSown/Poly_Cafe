package poly.cafe.util;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import poly.cafe.entity.Category;
import poly.cafe.util.XJdbc;
import poly.cafe.util.XQuery;

public class Testmain {
    public static void main(String[] args) {
        try {
            // Xóa dữ liệu cũ nếu đã tồn tại (tránh lỗi trùng khóa chính)
            String deleteSql = "DELETE FROM Categories WHERE Id IN (?, ?)";
            XJdbc.executeUpdate(deleteSql, "C13", "C14");

            // Thêm mới dữ liệu
            String insertSql = "INSERT INTO Categories (Id, Name) VALUES(?, ?)";
            XJdbc.executeUpdate(insertSql, "C13", "Loại 3");
            XJdbc.executeUpdate(insertSql, "C14", "Loại 2");
            System.out.println("Đã thêm dữ liệu thành công!");

            // Truy vấn thô bằng ResultSet
            String selectSql = "SELECT * FROM Categories WHERE Name LIKE ?";
            ResultSet rs = XJdbc.executeQuery(selectSql, "%Loại%");
            System.out.println("Kết quả từ ResultSet:");
            while (rs.next()) {
                System.out.println("- " + rs.getString("Id") + ": " + rs.getString("Name"));
            }

            // Truy xuất nhiều bản ghi dạng List<Category>
            List<Category> beans = XQuery.getBeanList(Category.class, selectSql, "%Loại%");
            System.out.println("Danh sách Category từ getBeanList:");
            for (Category c : beans) {
                if (c != null) {
                    System.out.println("- " + c.getId() + ": " + c.getName());
                }
            }

            // Truy xuất một bản ghi (tránh null pointer)
            Category bean = XQuery.getSingleBean(Category.class, "SELECT * FROM Categories WHERE Id=?", "C14");
            if (bean != null) {
                System.out.println("Truy vấn 1 Category (Id = C14): " + bean.getId() + " - " + bean.getName());
            } else {
                System.out.println("Không tìm thấy Category với Id = C14");
            }

            // Truy vấn 1 giá trị đơn
            String scalarSql = "SELECT MAX(Id) FROM Categories WHERE Name LIKE ?";
            String id = (String) XJdbc.getValue(scalarSql, "%Loại%");
            System.out.println("Max Id: " + id);

        } catch (SQLException e) {
            System.err.println("SQL Error: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Other Error: " + e.getMessage());
        }
    }
}

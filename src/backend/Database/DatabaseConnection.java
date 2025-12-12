package src.backend.Database;

import java.sql.Connection;
import java.sql.DriverManager;

public class DatabaseConnection {
    // Lấy URL và thông tin đăng nhập từ class Initializer luôn cho đồng bộ
    private static final String URL = DatabaseInitializer.DB_URL;
    private static final String USER = "java_app"; 
    private static final String PASS = "MyStrongPass#2025";

    public static Connection getConnection() {
        try {
            // Trước khi kết nối, đảm bảo DB đã tồn tại (Gọi hàm khởi tạo)
            // Tuy nhiên, để tránh gọi lại nhiều lần, việc gọi DatabaseInitializer.initialize()
            // nên được đặt ở hàm main() của chương trình chính.
            
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(URL, USER, PASS);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
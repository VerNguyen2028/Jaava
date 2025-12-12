package src.backend.Database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseInitializer {

    // Cấu hình Server (Lưu ý: URL ban đầu chưa có tên DB)
    private static final String SERVER_URL = "jdbc:mysql://localhost:3306/?useSSL=false&allowPublicKeyRetrieval=true";
    private static final String DB_NAME = "qlns_database";
    private static final String USER = "java_app";   
    private static final String PASS = "MyStrongPass#2025"; 

    // URL đầy đủ sau khi đã có DB
    public static final String DB_URL = "jdbc:mysql://localhost:3306/" + DB_NAME + "?useSSL=false&allowPublicKeyRetrieval=true&characterEncoding=UTF-8";

    public static void initialize() {
        System.out.println("Dang kiem tra va khoi tao Co so du lieu...");
        
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            try (Connection conn = DriverManager.getConnection(SERVER_URL, USER, PASS);
                 Statement stmt = conn.createStatement()) {
                
                String sqlCreateDB = "CREATE DATABASE IF NOT EXISTS " + DB_NAME + " CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci";
                stmt.executeUpdate(sqlCreateDB);
                System.out.println("- Da kiem tra/tao Database: " + DB_NAME);
            }

            try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
                 Statement stmt = conn.createStatement()) {

                
                // Bảng Phòng ban
                stmt.executeUpdate("CREATE TABLE IF NOT EXISTS phongban (" +
                        "MaPhongBan INT AUTO_INCREMENT PRIMARY KEY, " +
                        "TenPhongBan VARCHAR(100) NOT NULL)"
                        );

                // Bảng Chức vụ
                stmt.executeUpdate("CREATE TABLE IF NOT EXISTS chucvu (" +
                        "MaChucVu INT AUTO_INCREMENT PRIMARY KEY, " +
                        "TenChucVu VARCHAR(100) NOT NULL, " +
                        "LuongCoBan DECIMAL(15, 0) NOT NULL)");

                // Bảng Ca làm việc
                stmt.executeUpdate("CREATE TABLE IF NOT EXISTS calamviec (" +
                        "MaCa INT AUTO_INCREMENT PRIMARY KEY, " +
                        "TenCa VARCHAR(50) NOT NULL, " +
                        "GioBatDau TIME NOT NULL, " +
                        "GioKetThuc TIME NOT NULL, " +
                        "HeSoLuong DECIMAL(3, 2) DEFAULT 1.0)");

                // Bảng Loại nghỉ phép
                stmt.executeUpdate("CREATE TABLE IF NOT EXISTS loainghiphep (" +
                        "MaLoaiNghi INT AUTO_INCREMENT PRIMARY KEY, " +
                        "TenLoai VARCHAR(100) NOT NULL, " +
                        "CoHuongLuong TINYINT(4) DEFAULT 1)");

                // Bảng Phân quyền
                stmt.executeUpdate("CREATE TABLE IF NOT EXISTS phanquyen (" +
                        "MaQuyen INT AUTO_INCREMENT PRIMARY KEY, " +
                        "TenQuyen VARCHAR(50) NOT NULL, " +
                        "MoTa TEXT)");

                // --- TẠO CÁC BẢNG NGHIỆP VỤ (CÓ KHÓA NGOẠI) ---

                // Bảng Nhân viên
                stmt.executeUpdate("CREATE TABLE IF NOT EXISTS nhanvien (" +
                        "MaNhanVien INT AUTO_INCREMENT PRIMARY KEY, " +
                        "HoTen VARCHAR(100) NOT NULL, " +
                        "NgaySinh DATE, " +
                        "SDT VARCHAR(15), " +
                        "DiaChi VARCHAR(255), " +
                        "GioiTinh ENUM('Nam', 'Nu', 'Khac') DEFAULT 'Nam', " +
                        "MaPhongBan INT, " +
                        "MaChucVu INT, " +
                        "MaQuyen INT, " +
                        "TrangThai TINYINT(4) DEFAULT 1, " +
                        "FOREIGN KEY (MaPhongBan) REFERENCES phongban(MaPhongBan), " +
                        "FOREIGN KEY (MaChucVu) REFERENCES chucvu(MaChucVu), " +
                        "FOREIGN KEY (MaQuyen) REFERENCES phanquyen(MaQuyen))");

                // Bảng Tài khoản
                stmt.executeUpdate("CREATE TABLE IF NOT EXISTS taikhoan (" +
                        "MaTaiKhoan INT AUTO_INCREMENT PRIMARY KEY, " +
                        "MaNhanVien INT UNIQUE NOT NULL, " +
                        "TenDangNhap VARCHAR(50) UNIQUE NOT NULL, " +
                        "MatKhau VARCHAR(255) NOT NULL, " +
                        "MaQuyen INT, " +
                        "FOREIGN KEY (MaNhanVien) REFERENCES nhanvien(MaNhanVien) ON DELETE CASCADE, " +
                        "FOREIGN KEY (MaQuyen) REFERENCES phanquyen(MaQuyen))");

                // Bảng Hợp đồng
                stmt.executeUpdate("CREATE TABLE IF NOT EXISTS hopdong (" +
                        "MaHopDong INT AUTO_INCREMENT PRIMARY KEY, " +
                        "MaNhanVien INT NOT NULL, " +
                        "LoaiHopDong VARCHAR(50), " +
                        "NgayBatDau DATE, " +
                        "NgayKetThuc DATE, " +
                        "NoiDung TEXT, " +
                        "TrangThai ENUM('HIEU_LUC', 'HET_HAN', 'HUY') DEFAULT 'HIEU_LUC', " +
                        "FOREIGN KEY (MaNhanVien) REFERENCES nhanvien(MaNhanVien) ON DELETE CASCADE)");

                // Bảng Đơn nghỉ phép
                stmt.executeUpdate("CREATE TABLE IF NOT EXISTS donnghiphep (" +
                        "MaDon INT AUTO_INCREMENT PRIMARY KEY, " +
                        "MaNhanVien INT NOT NULL, " +
                        "MaLoaiNghi INT NOT NULL, " +
                        "NgayBatDau DATE NOT NULL, " +
                        "NgayKetThuc DATE NOT NULL, " +
                        "LyDo TEXT, " +
                        "TrangThai ENUM('CHO_DUYET', 'DA_DUYET', 'TU_CHOI') DEFAULT 'CHO_DUYET', " +
                        "FOREIGN KEY (MaNhanVien) REFERENCES nhanvien(MaNhanVien), " +
                        "FOREIGN KEY (MaLoaiNghi) REFERENCES loainghiphep(MaLoaiNghi))");

                // Bảng Chấm công
                stmt.executeUpdate("CREATE TABLE IF NOT EXISTS chamcong (" +
                        "MaChamCong INT AUTO_INCREMENT PRIMARY KEY, " +
                        "MaNhanVien INT NOT NULL, " +
                        "MaCa INT NOT NULL, " +
                        "NgayLamViec DATE NOT NULL, " +
                        "GioVao TIME, " +
                        "GioRa TIME, " +
                        "TrangThai ENUM('DI_MUON', 'VE_SOM', 'DU_GIO', 'VANG') DEFAULT 'DU_GIO', " +
                        "FOREIGN KEY (MaNhanVien) REFERENCES nhanvien(MaNhanVien), " +
                        "FOREIGN KEY (MaCa) REFERENCES calamviec(MaCa))");

                System.out.println("- Da kiem tra/tao toan bo Bang (Tables).");
                
                seedData(stmt);
            }

        } catch (Exception e) {
            e.printStackTrace();
            System.err.println("Loi khoi tao Database: " + e.getMessage());
        }
    }

    private static void seedData(Statement stmt) throws SQLException {
        String checkData = "SELECT COUNT(*) FROM phanquyen";
        var rs = stmt.executeQuery(checkData);
        if (rs.next() && rs.getInt(1) == 0) {
            System.out.println("- Phat hien CSDL trong, dang them du lieu mau...");
            
            stmt.executeUpdate("INSERT INTO phanquyen (TenQuyen, MoTa) VALUES ('ADMIN', 'Quan tri vien'), ('NHAN_VIEN', 'Nhan vien')");
            stmt.executeUpdate("INSERT INTO phongban (TenPhongBan) VALUES " + "('Technical'), ('Marketing'), ('HR'), ('Sales'), ('Financial')");
            stmt.executeUpdate("INSERT INTO chucvu (TenChucVu, LuongCoBan) VALUES ('Giam Doc', 50000000), ('Truong Phong', 30000000), ('Nhan Vien', 10000000)");
            stmt.executeUpdate("INSERT INTO calamviec (TenCa, GioBatDau, GioKetThuc, HeSoLuong) VALUES ('Ca Hanh Chinh', '08:00:00', '17:00:00', 1.0)");
            
            stmt.executeUpdate("INSERT INTO nhanvien (HoTen, MaPhongBan, MaChucVu, MaQuyen, NgaySinh, SDT, DiaChi, GioiTinh) VALUES ('Admin', 1, 1, 1, '1990-01-01', '0123456789', 'Da Nang', 'Nam')");
            
            stmt.executeUpdate("INSERT INTO taikhoan (MaNhanVien, TenDangNhap, MatKhau, MaQuyen) " +
                    "VALUES (1, 'admin', 'e10adc3949ba59abbe56e057f20f883e', 1)");
            
            System.out.println("- Da them du lieu mau thanh cong!");
        } else {
            System.out.println("- Du lieu da ton tai, bo qua buoc Seed Data.");
        }
    }
}
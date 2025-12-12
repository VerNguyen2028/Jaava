package src.backend.Dao;

import src.backend.Dto.TaiKhoanDTO;
import src.backend.Database.DatabaseConnection;
import src.backend.Utils.MD5Util;
import java.sql.*;

public class TaiKhoanDAO {
    
    public TaiKhoanDTO login(String user, String pass) {
        // String sql = "SELECT * FROM taikhoan WHERE username = ? AND password = ?";
        String sql = "SELECT tk.*, pq.TenQuyen FROM taikhoan tk " +
                     "JOIN phanquyen pq ON tk.MaQuyen = pq.MaQuyen " +
                     "WHERE tk.TenDangNhap = ? AND tk.MatKhau = ?";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setString(1, user);
            ps.setString(2, MD5Util.encrypt(pass)); // Mã hóa pass nhập vào để so sánh
            
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new TaiKhoanDTO(
                    rs.getInt("MaTaiKhoan"),
                    rs.getString("TenDangNhap"),
                    rs.getString("TenQuyen"),
                    rs.getInt("MaNhanVien")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // Đổi mật khẩu
    public boolean changePassword(int maTK, String newPass) {
        String sql = "UPDATE taikhoan SET MatKhau = ? WHERE MaTaiKhoan = ?";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setString(1, MD5Util.encrypt(newPass));
            ps.setInt(2, maTK);
            
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}
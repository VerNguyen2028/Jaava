package src.backend.Dao;

import src.backend.Database.DatabaseConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class YeuCauDAO {
    
    // Gửi yêu cầu (Nhân viên dùng)
    public boolean createRequest(int maNV, String loaiYC, String noiDung) {
        String sql = "INSERT INTO yeucau(ma_nv, loai_yc, noi_dung, trang_thai) VALUES (?, ?, ?, 'CHO_DUYET')";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, maNV);
            ps.setString(2, loaiYC);
            ps.setString(3, noiDung);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // Duyệt yêu cầu (Admin dùng)
    public boolean approveRequest(int maYC, String trangThaiMoi) { // trangThaiMoi = DA_DUYET hoặc TU_CHOI
        String sql = "UPDATE yeucau SET trang_thai = ? WHERE ma_yc = ?";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, trangThaiMoi);
            ps.setInt(2, maYC);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}
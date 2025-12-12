package src.backend.Dao;

import src.backend.Dto.NhanVienDTO;
import src.backend.Database.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;

public class NhanVienDAO {

    public ArrayList<NhanVienDTO> getAll() {
        ArrayList<NhanVienDTO> list = new ArrayList<>();
        String sql = "SELECT nv.*, pb.TenPhongBan " +
                     "FROM nhanvien nv " +
                     "LEFT JOIN phongban pb ON nv.MaPhongBan = pb.MaPhongBan " +
                     "WHERE nv.TrangThai = 1"; // 1 là Đang làm việc
        
        try (Connection con = DatabaseConnection.getConnection();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                NhanVienDTO nv = new NhanVienDTO();
                nv.setMaNV(rs.getInt("MaNhanVien"));
                nv.setHoTen(rs.getString("HoTen"));
                nv.setGioiTinh(rs.getString("GioiTinh"));
                nv.setSdt(rs.getString("SDT"));
                nv.setDiaChi(rs.getString("DiaChi"));
                
                nv.setMaPB(rs.getInt("MaPhongBan"));
                
                nv.setTenPhongBan(rs.getString("TenPhongBan"));
                
                list.add(nv);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public NhanVienDTO getById(int maNV) {
        String sql = "SELECT * FROM nhanvien WHERE MaNhanVien = ?";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, maNV);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                NhanVienDTO nv = new NhanVienDTO();
                nv.setMaNV(rs.getInt("MaNhanVien"));
                nv.setHoTen(rs.getString("HoTen"));
                nv.setSdt(rs.getString("SDT"));
                nv.setDiaChi(rs.getString("DiaChi"));
                return nv;
            }
        } catch (Exception e) { e.printStackTrace(); }
        return null;
    }

    public boolean add(NhanVienDTO nv) {
        String sql = "INSERT INTO nhanvien(HoTen, NgaySinh, GioiTinh, SDT, DiaChi, MaPhongBan, TrangThai) VALUES (?, ?, ?, ?, ?, ?, 1)";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setString(1, nv.getHoTen());
            ps.setDate(2, nv.getNgaySinh());
            ps.setString(3, nv.getGioiTinh());
            ps.setString(4, nv.getSdt());
            ps.setString(5, nv.getDiaChi());
            ps.setInt(6, nv.getMaPB());
            
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // Cập nhật nhân viên
    // public boolean update(NhanVienDTO nv) {
    //     String sql = "UPDATE nhanvien SET HoTen=?, SDT=?, DiaChi=?, MaPhongBan=?, MaChucVu=? WHERE MaNhanVien=?";
    //     try (Connection con = DatabaseConnection.getConnection();
    //          PreparedStatement ps = con.prepareStatement(sql)) {
    //         ps.setString(1, nv.getHoTen());
    //         ps.setString(2, nv.getSdt());
    //         ps.setString(3, nv.getDiaChi());
    //         ps.setInt(4, nv.getMaPB());
    //         // ps.setInt(5, nv.getMaCV());
    //         ps.setInt(6, nv.getMaNV());
    //         return ps.executeUpdate() > 0;
    //     } catch (SQLException e) { e.printStackTrace(); }
    //     return false;
    // }

    // Xóa nhân viên (Xóa mềm)
    public boolean delete(int maNV) {
        // Sửa trạng thái thành 0 (Đã nghỉ)
        String sql = "UPDATE nhanvien SET TrangThai = 0 WHERE MaNhanVien = ?";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, maNV);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); }
        return false;
    }
    
    // Tìm kiếm
    public ArrayList<NhanVienDTO> search(String keyword) {
        ArrayList<NhanVienDTO> list = new ArrayList<>();
        String sql = "SELECT * FROM nhanvien WHERE (HoTen LIKE ? OR SDT LIKE ?) AND TrangThai = 1";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            String query = "%" + keyword + "%";
            ps.setString(1, query);
            ps.setString(2, query);
            ResultSet rs = ps.executeQuery();
            while(rs.next()) {
                NhanVienDTO nv = new NhanVienDTO();
                nv.setMaNV(rs.getInt("MaNhanVien"));
                nv.setHoTen(rs.getString("HoTen"));
                nv.setSdt(rs.getString("SDT"));
                // ... set các trường khác nếu cần
                list.add(nv);
            }
        } catch (Exception e) { e.printStackTrace(); }
        return list;
    }
    public ArrayList<NhanVienDTO> getByPhongBan(int maPB) {
        ArrayList<NhanVienDTO> list = new ArrayList<>();
        String sql = "SELECT nv.*, pb.TenPhongBan " +
                     "FROM nhanvien nv " +
                     "LEFT JOIN phongban pb ON nv.MaPhongBan = pb.MaPhongBan " +
                     "WHERE nv.TrangThai = 1 AND nv.MaPhongBan = ?"; // Thêm điều kiện lọc
        
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setInt(1, maPB); // Truyền mã phòng ban vào
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {
                NhanVienDTO nv = new NhanVienDTO();
                nv.setMaNV(rs.getInt("MaNhanVien"));
                nv.setHoTen(rs.getString("HoTen"));
                nv.setNgaySinh(rs.getDate("NgaySinh"));
                nv.setGioiTinh(rs.getString("GioiTinh"));
                nv.setSdt(rs.getString("SDT"));
                nv.setDiaChi(rs.getString("DiaChi"));
                nv.setMaPB(rs.getInt("MaPhongBan"));
                // nv.setMaCV(rs.getInt("MaChucVu"));
                nv.setTenPhongBan(rs.getString("TenPhongBan"));
                // nv.setTenChucVu(rs.getString("TenChucVu"));
                
                list.add(nv);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // Cập nhật nhân viên
    public boolean update(NhanVienDTO nv) {
        // SỬA LỖI: Cập nhật đầy đủ các trường
        String sql = "UPDATE nhanvien SET HoTen=?, NgaySinh=?, GioiTinh=?, SDT=?, DiaChi=?, MaPhongBan=? WHERE MaNhanVien=?";
        
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setString(1, nv.getHoTen());
            ps.setDate(2, nv.getNgaySinh());
            ps.setString(3, nv.getGioiTinh());
            ps.setString(4, nv.getSdt());
            ps.setString(5, nv.getDiaChi());
            ps.setInt(6, nv.getMaPB());
            
            // Tham số cuối cùng là Mã NV để biết sửa ai
            ps.setInt(7, nv.getMaNV());
            
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { 
            e.printStackTrace(); 
        }
        return false;
    }
}
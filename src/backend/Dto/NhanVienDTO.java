package src.backend.Dto;

import java.sql.Date;

public class NhanVienDTO {
    private int maNV;
    private String hoTen;
    private String gioiTinh;
    private String sdt;
    private String diaChi;
    private String email;
    private int maPB;
    private String tenPhongBan;
    private Date ngaySinh;

    public NhanVienDTO() {}

    public NhanVienDTO(int maNV, String hoTen, String sdt, String email, String tenPhongBan) {
        this.maNV = maNV;
        this.hoTen = hoTen;
        this.sdt = sdt;
        this.email = email;
        this.tenPhongBan = tenPhongBan;
    }

    public NhanVienDTO(String hoTen, Date ngaySinh, String gioiTinh, String sdt, String diaChi, String email, int maPB, int maCV) {
        this.hoTen = hoTen;
        this.ngaySinh = ngaySinh;
        this.gioiTinh = gioiTinh;
        this.sdt = sdt;
        this.diaChi = diaChi;
        this.email = email;
        this.maPB = maPB;
    }

    public int getMaNV() { return maNV; }
    public void setMaNV(int maNV) { this.maNV = maNV; }
    public String getHoTen() { return hoTen; }
    public void setHoTen(String hoTen) { this.hoTen = hoTen; }
    public Date getNgaySinh() { return ngaySinh; }
    public void setNgaySinh(Date ngaySinh) { this.ngaySinh = ngaySinh; }
    public String getGioiTinh() { return gioiTinh; }
    public void setGioiTinh(String gioiTinh) { this.gioiTinh = gioiTinh; }
    public String getSdt() { return sdt; }
    public void setSdt(String sdt) { this.sdt = sdt; }
    public String getDiaChi() { return diaChi; }
    public void setDiaChi(String diaChi) { this.diaChi = diaChi; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public int getMaPB() { return maPB; }
    public void setMaPB(int maPB) { this.maPB = maPB; }
    public String getTenPhongBan() { return tenPhongBan; }
    public void setTenPhongBan(String tenPhongBan) { this.tenPhongBan = tenPhongBan; }

}
package src.backend.Dto;

public class TaiKhoanDTO {
    private int maTK;
    private String username;
    private String role; // ADMIN hoặc EMPLOYEE
    private int maNV;

    public TaiKhoanDTO(int maTK, String username, String role, int maNV) {
        this.maTK = maTK;
        this.username = username;
        this.role = role;
        this.maNV = maNV;
    }

    // Getters
    public String getRole() { return role; }
    public int getMaNV() { return maNV; }
    public String getUsername() { return username; }
}
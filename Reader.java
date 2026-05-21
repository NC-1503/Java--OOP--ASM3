package library;

import java.util.ArrayList;
import java.util.List;

public class Reader {
    private String maDocGia;
    private String hoTen;
    private String email;
    private ReaderType loaiThe;
    private List<BorrowSlip> danhSachPhieuMuon;

    public Reader(String maDocGia, String hoTen, String email, ReaderType loaiThe) {
        this.maDocGia = maDocGia;
        this.hoTen = hoTen;
        this.email = email;
        this.loaiThe = loaiThe;
        this.danhSachPhieuMuon = new ArrayList<>();
    }
    
    public String getMaDocGia() { return maDocGia; }
    public String getHoTen() { return hoTen; }
    public String getEmail() { return email; }
    public ReaderType getLoaiThe() { return loaiThe; }
    public List<BorrowSlip> getDanhSachPhieuMuon() { return danhSachPhieuMuon; }
    
    public void setMaDocGia(String maDocGia) { this.maDocGia = maDocGia; }
    public void setHoTen(String hoTen) { this.hoTen = hoTen; }
    public void setEmail(String email) { this.email = email; }
    public void setLoaiThe(ReaderType loaiThe) { this.loaiThe = loaiThe; }
    
    public int soSachDangMuon() {
        int count = 0;
        for (BorrowSlip phieu : danhSachPhieuMuon) {
            if (!phieu.isDaTra()) {
                count++;
            }
        }
        return count;
    }
    
    public boolean coTheMusonThem() {
        return soSachDangMuon() < loaiThe.getGioiHanMuon();
    }
    
    public void themPhieuMuon(BorrowSlip phieu) {
        danhSachPhieuMuon.add(phieu);
    }

    @Override
    public String toString() {
        return String.format("[%s] %s | %s | %s | Đang mượn: %d/%d",
                maDocGia, hoTen, email, loaiThe,
                soSachDangMuon(), loaiThe.getGioiHanMuon());
    }
}

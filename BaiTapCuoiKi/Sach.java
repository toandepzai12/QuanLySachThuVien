package BaiTapCuoiKi;

import java.time.Year;

public abstract class Sach implements ITinhTien {
    private String maSach;
    private String tieuDe;
    private String tacGia;
    private int namXuatBan;
    private double donGia;
    private int soLuong;
    private String nhaXuatBan;

    public Sach() {
    }

    public Sach(String maSach, String tieuDe, String tacGia, int namXuatBan,
                double donGia, int soLuong, String nhaXuatBan) {
        setMaSach(maSach);
        setTieuDe(tieuDe);
        setTacGia(tacGia);
        setNamXuatBan(namXuatBan);
        setDonGia(donGia);
        setSoLuong(soLuong);
        setNhaXuatBan(nhaXuatBan);
    }

    public String getMaSach() {
        return maSach;
    }

    public void setMaSach(String maSach) {
        if (maSach == null || maSach.trim().isEmpty()) {
            throw new IllegalArgumentException("Ma sach khong duoc de trong!");
        }
        this.maSach = maSach.trim();
    }

    public String getTieuDe() {
        return tieuDe;
    }

    public void setTieuDe(String tieuDe) {
        if (tieuDe == null || tieuDe.trim().isEmpty()) {
            throw new IllegalArgumentException("Tieu de khong duoc de trong!");
        }
        this.tieuDe = tieuDe.trim();
    }

    public String getTacGia() {
        return tacGia;
    }

    public void setTacGia(String tacGia) {
        this.tacGia = (tacGia == null) ? "" : tacGia.trim();
    }

    public int getNamXuatBan() {
        return namXuatBan;
    }

    public void setNamXuatBan(int namXuatBan) {
        int namHienTai = Year.now().getValue();
        if (namXuatBan < 1500 || namXuatBan > namHienTai) {
            throw new IllegalArgumentException(
                "Nam xuat ban khong hop le (phai tu 1500 den " + namHienTai + ")!"
            );
        }
        this.namXuatBan = namXuatBan;
    }

    public double getDonGia() {
        return donGia;
    }

    public void setDonGia(double donGia) {
        if (donGia <= 0) {
            throw new IllegalArgumentException("Don gia phai lon hon 0!");
        }
        this.donGia = donGia;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) {
        if (soLuong < 0) {
            throw new IllegalArgumentException("So luong khong duoc la so am!");
        }
        this.soLuong = soLuong;
    }

    public String getNhaXuatBan() {
        return nhaXuatBan;
    }

    public void setNhaXuatBan(String nhaXuatBan) {
        this.nhaXuatBan = (nhaXuatBan == null) ? "" : nhaXuatBan.trim();
    }

    // Phuong thuc chuyen doi sang dinh dang dong ghi file SACH.TXT
    public abstract String toFileString();

    @Override
    public String toString() {
        return String.format("Ma: %s | Tieu de: %s | Tac gia: %s | Nam XB: %d | Don gia: %,.0f | SL: %d | NXB: %s",
                maSach, tieuDe, tacGia, namXuatBan, donGia, soLuong, nhaXuatBan);
    }
}

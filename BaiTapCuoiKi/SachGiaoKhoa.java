package BaiTapCuoiKi;

public class SachGiaoKhoa extends Sach {
    private String tinhTrang; // "moi" hoac "cu"

    public SachGiaoKhoa() {
        super();
    }

    public SachGiaoKhoa(String maSach, String tieuDe, String tacGia, int namXuatBan,
                        double donGia, int soLuong, String nhaXuatBan, String tinhTrang) {
        super(maSach, tieuDe, tacGia, namXuatBan, donGia, soLuong, nhaXuatBan);
        setTinhTrang(tinhTrang);
    }

    public String getTinhTrang() {
        return tinhTrang;
    }

    public void setTinhTrang(String tinhTrang) {
        if (tinhTrang == null || (!tinhTrang.equalsIgnoreCase("moi") && !tinhTrang.equalsIgnoreCase("cu"))) {
            throw new IllegalArgumentException("Tinh trang chi duoc nhap 'moi' hoac 'cu'!");
        }
        this.tinhTrang = tinhTrang.toLowerCase();
    }

    @Override
    public double tinhThanhTien() {
        if (tinhTrang.equalsIgnoreCase("moi")) {
            return getSoLuong() * getDonGia();
        }
        return getSoLuong() * getDonGia() * 0.5;
    }

    @Override
    public String toFileString() {
        return String.format("SGK;%s;%s;%s;%d;%.2f;%d;%s;%s",
                getMaSach(), getTieuDe(), getTacGia(), getNamXuatBan(),
                getDonGia(), getSoLuong(), getNhaXuatBan(), tinhTrang);
    }

    @Override
    public String toString() {
        return "[SGK] " + super.toString()
                + String.format(" | Tinh trang: %s | Thanh tien: %,.0f VND", tinhTrang, tinhThanhTien());
    }
}

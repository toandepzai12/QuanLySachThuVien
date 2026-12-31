package BaiTapCuoiKi;

public class SachThamKhao extends Sach {
    private double thue;

    public SachThamKhao() {
        super();
    }

    public SachThamKhao(String maSach, String tieuDe, String tacGia, int namXuatBan,
                        double donGia, int soLuong, String nhaXuatBan, double thue) {
        super(maSach, tieuDe, tacGia, namXuatBan, donGia, soLuong, nhaXuatBan);
        setThue(thue);
    }

    public double getThue() {
        return thue;
    }

    public void setThue(double thue) {
        if (thue < 0) {
            throw new IllegalArgumentException("Thue khong duoc am!");
        }
        this.thue = thue;
    }

    @Override
    public double tinhThanhTien() {
        return getSoLuong() * getDonGia() + thue;
    }

    @Override
    public String toFileString() {
        return String.format("STK;%s;%s;%s;%d;%.2f;%d;%s;%.2f",
                getMaSach(), getTieuDe(), getTacGia(), getNamXuatBan(),
                getDonGia(), getSoLuong(), getNhaXuatBan(), thue);
    }

    @Override
    public String toString() {
        return "[STK] " + super.toString()
                + String.format(" | Thue: %,.0f | Thanh tien: %,.0f VND", thue, tinhThanhTien());
    }
}

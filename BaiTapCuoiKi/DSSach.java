package BaiTapCuoiKi;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class DSSach {
    private ArrayList<Sach> danhSach = new ArrayList<>();

    public void themSach(Sach sach) {
        for (Sach s : danhSach) {
            if (s.getMaSach().equalsIgnoreCase(sach.getMaSach())) {
                throw new IllegalArgumentException("Ma sach '" + sach.getMaSach() + "' da ton tai!");
            }
        }
        danhSach.add(sach);
    }

    public void hienThiTatCa() {
        if (danhSach.isEmpty()) {
            System.out.println("Danh sach sach hien dang rong!");
            return;
        }
        System.out.println("=== DANH SACH SACH TRONG THU VIEN ===");
        for (Sach s : danhSach) {
            System.out.println(s.toString()); // Da hinh
        }
    }

    public Sach timKiemSach(String maSach) throws BookNotFoundException {
        for (Sach s : danhSach) {
            if (s.getMaSach().equalsIgnoreCase(maSach)) {
                return s;
            }
        }
        throw new BookNotFoundException("Khong tim thay sach co ma: " + maSach);
    }

    public void xoaSach(String maSach) throws BookNotFoundException {
        Sach s = timKiemSach(maSach);
        danhSach.remove(s);
    }

    public void suaSach(String maSach, String tieuDeMoi, String tacGiaMoi,
                        int namMoi, double donGiaMoi, int soLuongMoi, String nxbMoi)
            throws BookNotFoundException {
        Sach s = timKiemSach(maSach);
        s.setTieuDe(tieuDeMoi);
        s.setTacGia(tacGiaMoi);
        s.setNamXuatBan(namMoi);
        s.setDonGia(donGiaMoi);
        s.setSoLuong(soLuongMoi);
        s.setNhaXuatBan(nxbMoi);
    }

    public void thongKeTongTien() {
        double tongSGK = 0;
        double tongSTK = 0;
        double tongTatCa = 0;

        for (Sach s : danhSach) {
            double tien = s.tinhThanhTien(); // Da hinh
            tongTatCa += tien;
            if (s instanceof SachGiaoKhoa) {
                tongSGK += tien;
            } else if (s instanceof SachThamKhao) {
                tongSTK += tien;
            }
        }

        System.out.println("=== THONG KE TONG TIEN ===");
        System.out.printf("Tong tien Sach Giao Khoa: %,.0f VND\n", tongSGK);
        System.out.printf("Tong tien Sach Tham Khao: %,.0f VND\n", tongSTK);
        System.out.printf("TONG TIEN TAT CA SACH: %,.0f VND\n", tongTatCa);
    }

    public double tinhTrungBinhDonGiaSTK() {
        double tongDonGia = 0;
        int dem = 0;
        for (Sach s : danhSach) {
            if (s instanceof SachThamKhao) {
                tongDonGia += s.getDonGia();
                dem++;
            }
        }
        return (dem == 0) ? 0 : (tongDonGia / dem);
    }

    public void xuatSGKTheoNXB(String nxb) {
        System.out.println("=== SACH GIAO KHOA CUA NXB: " + nxb + " ===");
        boolean timThay = false;
        for (Sach s : danhSach) {
            if (s instanceof SachGiaoKhoa && s.getNhaXuatBan().equalsIgnoreCase(nxb)) {
                System.out.println(s.toString());
                timThay = true;
            }
        }
        if (!timThay) {
            System.out.println("Khong tim thay Sach Giao Khoa nao cua NXB " + nxb);
        }
    }

    // Ghi du lieu vao file SACH.TXT bang FileWriter va BufferedWriter
    public void ghiFile(String tenFile) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(tenFile))) {
            for (Sach s : danhSach) {
                bw.write(s.toFileString());
                bw.newLine();
            }
        }
    }

    // Doc du lieu tu file SACH.TXT bang FileReader va BufferedReader
    public void docFile(String tenFile) throws IOException {
        danhSach.clear();
        int dongLoi = 0;
        try (BufferedReader br = new BufferedReader(new FileReader(tenFile))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                try {
                    String[] p = line.split(";");
                    if (p.length != 9) {
                        throw new IllegalArgumentException("Sai so luong truong du lieu");
                    }
                    String loai = p[0].trim();
                    String ma = p[1].trim();
                    String tieuDe = p[2].trim();
                    String tacGia = p[3].trim();
                    int namXB = Integer.parseInt(p[4].trim());
                    double donGia = Double.parseDouble(p[5].trim());
                    int soLuong = Integer.parseInt(p[6].trim());
                    String nxb = p[7].trim();

                    if (loai.equalsIgnoreCase("SGK")) {
                        String tinhTrang = p[8].trim();
                        themSach(new SachGiaoKhoa(ma, tieuDe, tacGia, namXB, donGia, soLuong, nxb, tinhTrang));
                    } else if (loai.equalsIgnoreCase("STK")) {
                        double thue = Double.parseDouble(p[8].trim());
                        themSach(new SachThamKhao(ma, tieuDe, tacGia, namXB, donGia, soLuong, nxb, thue));
                    } else {
                        throw new IllegalArgumentException("Loai sach khong hop le: " + loai);
                    }
                } catch (Exception e) {
                    dongLoi++;
                    System.out.println("Bo qua dong du lieu loi: " + line + " (" + e.getMessage() + ")");
                }
            }
        }
        System.out.println("=> Doc file xong! Da tai " + danhSach.size() + " sach hop le (bo qua " + dongLoi + " dong loi).");
    }
}

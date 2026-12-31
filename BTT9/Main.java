package BTT9;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Sach> danhSach = new ArrayList<>();

        // 1. Nhap danh sach cac loai sach
        System.out.print("Nhap so luong Sach Giao Khoa: ");
        int nSGK = sc.nextInt();
        sc.nextLine();
        for (int i = 0; i < nSGK; i++) {
            System.out.println("\n--- Nhap Sach Giao Khoa thu " + (i + 1) + " ---");
            SachGiaoKhoa sgk = new SachGiaoKhoa();
            sgk.nhap(sc);
            danhSach.add(sgk);
        }

        System.out.print("\nNhap so luong Sach Tham Khao: ");
        int nSTK = sc.nextInt();
        sc.nextLine();
        for (int i = 0; i < nSTK; i++) {
            System.out.println("\n--- Nhap Sach Tham Khao thu " + (i + 1) + " ---");
            SachThamKhao stk = new SachThamKhao();
            stk.nhap(sc);
            danhSach.add(stk);
        }

        // 2. Xuat danh sach cac loai sach
        System.out.println("\n=== DANH SACH CAC LOAI SACH ===");
        for (Sach s : danhSach) {
            s.xuat();
        }

        // 3. Tinh tong thanh tien cho tung loai & 4. Tinh TBC don gia sach tham khao
        double tongTienSGK = 0;
        double tongTienSTK = 0;
        double tongDonGiaSTK = 0;
        int demSTK = 0;

        for (Sach s : danhSach) {
            if (s instanceof SachGiaoKhoa) {
                tongTienSGK += s.tinhThanhTien();
            } else if (s instanceof SachThamKhao) {
                tongTienSTK += s.tinhThanhTien();
                tongDonGiaSTK += s.getDonGia();
                demSTK++;
            }
        }

        System.out.println("\n=== THONG KE ===");
        System.out.printf("Tong thanh tien Sach Giao Khoa: %,.0f VND\n", tongTienSGK);
        System.out.printf("Tong thanh tien Sach Tham Khao: %,.0f VND\n", tongTienSTK);

        if (demSTK > 0) {
            System.out.printf("Trung binh cong don gia Sach Tham Khao: %,.0f VND\n", (tongDonGiaSTK / demSTK));
        } else {
            System.out.println("Khong co Sach Tham Khao de tinh trung binh cong don gia.");
        }

        // 5. Xuat ra cac sach giao khoa cua nha xuat ban X
        System.out.print("\nNhap ten Nha Xuat Ban (X) can tim Sach Giao Khoa: ");
        String nxbCanTim = sc.nextLine();

        System.out.println("=== SACH GIAO KHOA CUA NXB " + nxbCanTim.toUpperCase() + " ===");
        boolean timThay = false;
        for (Sach s : danhSach) {
            if (s instanceof SachGiaoKhoa && s.getNhaXuatBan().equalsIgnoreCase(nxbCanTim)) {
                s.xuat();
                timThay = true;
            }
        }
        if (!timThay) {
            System.out.println("Khong tim thay Sach Giao Khoa nao cua NXB " + nxbCanTim);
        }

        sc.close();
    }
}

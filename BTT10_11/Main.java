package BTT10;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Sach> danhSachSach = new ArrayList<>();

        System.out.print("Nhap so luong Sach Giao Khoa: ");
        int nSGK = sc.nextInt();
        sc.nextLine();
        for (int i = 0; i < nSGK; i++) {
            System.out.println("\n--- Nhap Sach Giao Khoa thu " + (i + 1) + " ---");
            SachGiaoKhoa sgk = new SachGiaoKhoa();
            sgk.nhap(sc);
            danhSachSach.add(sgk);
        }

        System.out.print("\nNhap so luong Sach Tham Khao: ");
        int nSTK = sc.nextInt();
        sc.nextLine();
        for (int i = 0; i < nSTK; i++) {
            System.out.println("\n--- Nhap Sach Tham Khao thu " + (i + 1) + " ---");
            SachThamKhao stk = new SachThamKhao();
            stk.nhap(sc);
            danhSachSach.add(stk);
        }

        System.out.println("\n=== DANH SACH SACH TRONG THU VIEN ===");
        double tongTienThuVien = 0;
        for (Sach s : danhSachSach) {
            s.xuat();
            tongTienThuVien += s.tinhThanhTien();
        }

        System.out.println("-------------------------------------");
        System.out.printf("TONG TIEN TAT CA CAC CUON SACH TRONG THU VIEN: %,.0f VND\n", tongTienThuVien);

        sc.close();
    }
}

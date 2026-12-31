package BaiThucHanh3;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Sach sachMacDinh = new Sach("S01", "Lap trinh huong doi tuong", "Nguyen Van A", 65000, 3);
        System.out.println("=== THONG TIN SACH KHOI TAO ===");
        sachMacDinh.hienThiThongTin();

        Sach sachNhap = new Sach();
        System.out.println("\n=== NHAP THONG TIN SACH MOI ===");
        sachNhap.nhapThongTin(sc);

        System.out.println("\n=== THONG TIN SACH VUA NHAP ===");
        sachNhap.hienThiThongTin();

        sc.close();
    }
}

package BaiThucHanhTuan7;

import java.util.ArrayList;
import java.util.Scanner;

public class Test {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Sach> danhSachSach = new ArrayList<>();

        // Tao mau bang constructor day du tham so
        danhSachSach.add(new Sach("S01", "Lap trinh Java", "Nguyen Van A", 2024, 15));

        System.out.print("Nhap so luong sach muon them: ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < n; i++) {
            System.out.println("\n--- Nhap thong tin sach thu " + (i + 1) + " ---");
            System.out.print("Ma sach: ");
            String ma = sc.nextLine();

            System.out.print("Tieu de: ");
            String tieuDe = sc.nextLine();

            System.out.print("Tac gia: ");
            String tacGia = sc.nextLine();

            System.out.print("Nam xuat ban: ");
            int namXB = sc.nextInt();

            System.out.print("So luong: ");
            int soLuong = sc.nextInt();
            sc.nextLine();

            Sach s = new Sach(ma, tieuDe, tacGia, namXB, soLuong);
            danhSachSach.add(s);
        }

        System.out.println("\n=== DANH SACH SACH TRONG THU VIEN ===");
        for (Sach s : danhSachSach) {
            s.hienThiThongTin();
        }

        sc.close();
    }
}

package BaiThucHanhTuan7;

import java.util.ArrayList;
import java.util.Scanner;

public class Test {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Sach> danhSachSach = new ArrayList<>();

        System.out.print("Nhap so luong sach muon them: ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < n; i++) {
            System.out.println("\n--- Nhap thong tin sach thu " + (i + 1) + " ---");
            Sach s = new Sach();

            System.out.print("Ma sach: ");
            s.maSach = sc.nextLine();

            System.out.print("Tieu de: ");
            s.tieuDe = sc.nextLine();

            System.out.print("Tac gia: ");
            s.tacGia = sc.nextLine();

            System.out.print("Nam xuat ban: ");
            s.namXuatBan = sc.nextInt();

            System.out.print("So luong: ");
            s.soLuong = sc.nextInt();
            sc.nextLine();

            danhSachSach.add(s);
        }

        System.out.println("\n=== DANH SACH SACH TRONG THU VIEN ===");
        for (Sach s : danhSachSach) {
            s.hienThiThongTin();
        }

        sc.close();
    }
}

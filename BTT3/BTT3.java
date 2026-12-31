package BTT3;

import java.util.Scanner;

public class BTT3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Bai 1: Nhap thong tin sach
        System.out.println("=== NHAP THONG TIN SACH ===");
        System.out.print("Nhap ma sach: ");
        String maSach = sc.nextLine();

        System.out.print("Nhap ten sach: ");
        String tenSach = sc.nextLine();

        System.out.print("Nhap tac gia: ");
        String tacGia = sc.nextLine();

        System.out.print("Nhap nam xuat ban: ");
        int namXuatBan = sc.nextInt();

        System.out.print("Nhap don gia: ");
        double donGia = sc.nextDouble();

        System.out.print("Nhap so luong: ");
        int soLuong = sc.nextInt();

        // Bai 2: Tinh thanh tien = don gia * so luong
        double thanhTien = donGia * soLuong;

        // Bai 3: Phi van chuyen = 5% gia tri sach
        double phiVanChuyen = thanhTien * 0.05;

        // Bai 4: Tong tien nhap = Thanh tien + Phi van chuyen
        double tongTienNhap = thanhTien + phiVanChuyen;

        // Hien thi thong tin va ket qua tinh toan
        System.out.println("\n=== THONG TIN SACH DA NHAP ===");
        System.out.println("Ma sach: " + maSach);
        System.out.println("Ten sach: " + tenSach);
        System.out.println("Tac gia: " + tacGia);
        System.out.println("Nam xuat ban: " + namXuatBan);
        System.out.printf("Don gia: %,.0f VND\n", donGia);
        System.out.println("So luong: " + soLuong);
        System.out.println("------------------------------");
        System.out.printf("Thanh tien: %,.0f VND\n", thanhTien);
        System.out.printf("Phi van chuyen (5%%): %,.0f VND\n", phiVanChuyen);
        System.out.printf("Tong tien nhap: %,.0f VND\n", tongTienNhap);

        sc.close();
    }
}

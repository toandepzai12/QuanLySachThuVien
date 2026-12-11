package baithuchanhtuan11;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Sach> danhSachSach = new ArrayList<>();

        System.out.print("Nhap so luong sach trong thu vien: ");
        int n = Integer.parseInt(scanner.nextLine());

        for (int i = 0; i < n; i++) {
            System.out.println("\n--- Nhap thong tin cuon sach thu " + (i + 1) + " ---");
            System.out.print("Chon loai (1: Sach giao khoa, 2: Sach tham khao): ");
            int loai = Integer.parseInt(scanner.nextLine());

            System.out.print("Ma sach: ");
            String maSach = scanner.nextLine();

            System.out.print("Ngay nhap (dd/mm/yyyy): ");
            String ngayNhap = scanner.nextLine();

            System.out.print("Don gia: ");
            double donGia = Double.parseDouble(scanner.nextLine());

            System.out.print("So luong: ");
            int soLuong = Integer.parseInt(scanner.nextLine());

            System.out.print("Nha xuat ban: ");
            String nhaXuatBan = scanner.nextLine();

            if (loai == 1) {
                System.out.print("Tinh trang (moi/cu): ");
                String tinhTrang = scanner.nextLine();
                danhSachSach.add(new SachGiaoKhoa(maSach, ngayNhap, donGia, soLuong, nhaXuatBan, tinhTrang));
            } else if (loai == 2) {
                System.out.print("Thue: ");
                double thue = Double.parseDouble(scanner.nextLine());
                danhSachSach.add(new SachThamKhao(maSach, ngayNhap, donGia, soLuong, nhaXuatBan, thue));
            } else {
                System.out.println("Loai sach khong hop le, bo qua cuon nay.");
            }
        }

        System.out.println("\n=== DANH SACH SACH TRONG THU VIEN ===");
        double tongTienTatCaSach = 0;
        for (Sach s : danhSachSach) {
            s.hienThiThongTin();
            tongTienTatCaSach += s.tinhThanhTien();
        }

        System.out.println("\nTong tien cua tat ca cac cuon sach trong thu vien: " + tongTienTatCaSach);

        scanner.close();
    }
}
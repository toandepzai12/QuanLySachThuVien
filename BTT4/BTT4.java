package BTT4;

import java.time.Year;
import java.util.Scanner;

public class BTT4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int namHienTai = Year.now().getValue();

        // Nhap thong tin sach (tu Tuan 3)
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

        // Bai 4: Dung switch chon loai sach
        System.out.println("Chon loai sach:");
        System.out.println("1. Sach giao khoa");
        System.out.println("2. Sach tham khao");
        System.out.println("3. Sach chuyen nganh");
        System.out.println("4. Sach khac");
        System.out.print("Lua chon cua ban (1-4): ");
        int chonLoai = sc.nextInt();

        String loaiSach;
        switch (chonLoai) {
            case 1:
                loaiSach = "Sach giao khoa";
                break;
            case 2:
                loaiSach = "Sach tham khao";
                break;
            case 3:
                loaiSach = "Sach chuyen nganh";
                break;
            case 4:
                loaiSach = "Sach khac";
                break;
            default:
                loaiSach = "Khong xac dinh";
                break;
        }

        // Bai 1: Kiem tra gia > 0, so luong >= 0, nam xuat ban hop le
        boolean hopLe = true;
        System.out.println("\n=== KIEM TRA DU LIEU ===");
        if (donGia <= 0) {
            System.out.println("Loi: Don gia phai lon hon 0!");
            hopLe = false;
        }
        if (soLuong < 0) {
            System.out.println("Loi: So luong phai lon hon hoac bang 0!");
            hopLe = false;
        }
        if (namXuatBan <= 0 || namXuatBan > namHienTai) {
            System.out.println("Loi: Nam xuat ban khong hop le (phai tu 1 den " + namHienTai + ")!");
            hopLe = false;
        }

        if (!hopLe) {
            System.out.println("=> Thong tin sach KHONG HOP LE. Vui long chay lai chuong trinh!");
        } else {
            System.out.println("=> Thong tin sach HOP LE.");

            // Tinh toan (tu Tuan 3)
            double thanhTien = donGia * soLuong;
            double phiVanChuyen = thanhTien * 0.05;
            double tongTienNhap = thanhTien + phiVanChuyen;

            // Bai 2: Phan loai gia
            String phanLoaiGia;
            if (donGia < 50000) {
                phanLoaiGia = "Sach gia thap";
            } else if (donGia <= 100000) {
                phanLoaiGia = "Sach gia trung binh";
            } else if (donGia <= 200000) {
                phanLoaiGia = "Sach gia cao";
            } else {
                phanLoaiGia = "Sach gia dac biet";
            }

            // Bai 3: Phan loai ton kho
            String tinhTrangTonKho;
            if (soLuong == 0) {
                tinhTrangTonKho = "Het sach";
            } else if (soLuong <= 5) {
                tinhTrangTonKho = "Sap het";
            } else if (soLuong <= 20) {
                tinhTrangTonKho = "Con it";
            } else {
                tinhTrangTonKho = "Con nhieu";
            }

            // Hien thi ket qua
            System.out.println("\n=== THONG TIN SACH ===");
            System.out.println("Ma sach: " + maSach);
            System.out.println("Ten sach: " + tenSach);
            System.out.println("Tac gia: " + tacGia);
            System.out.println("Loai sach: " + loaiSach);
            System.out.println("Nam xuat ban: " + namXuatBan);
            System.out.printf("Don gia: %,.0f VND (%s)\n", donGia, phanLoaiGia);
            System.out.println("So luong: " + soLuong + " (" + tinhTrangTonKho + ")");
            System.out.println("------------------------------");
            System.out.printf("Thanh tien: %,.0f VND\n", thanhTien);
            System.out.printf("Phi van chuyen (5%%): %,.0f VND\n", phiVanChuyen);
            System.out.printf("Tong tien nhap: %,.0f VND\n", tongTienNhap);
        }

        sc.close();
    }
}

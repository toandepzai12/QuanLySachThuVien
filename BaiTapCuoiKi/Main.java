package BaiTapCuoiKi;

import java.io.IOException;
import java.util.Scanner;

public class Main {
    private static final String FILE_NAME = "SACH.TXT";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DSSach ds = new DSSach();

        // Them san 2 cuon sach mau de de kiem thu
        ds.themSach(new SachGiaoKhoa("SGK01", "Toan 12", "Bo GD", 2024, 25000, 10, "Giao Duc", "moi"));
        ds.themSach(new SachThamKhao("STK01", "Lap trinh Java", "Nguyen Van A", 2025, 120000, 5, "Kim Dong", 15000));

        int chon = -1;
        do {
            System.out.println("\n========= QUAN LY THU VIEN (OOP) =========");
            System.out.println("1. Them Sach Giao Khoa");
            System.out.println("2. Them Sach Tham Khao");
            System.out.println("3. Hien thi tat ca sach");
            System.out.println("4. Tim kiem sach theo ma");
            System.out.println("5. Sua thong tin sach theo ma");
            System.out.println("6. Xoa sach theo ma");
            System.out.println("7. Thong ke tong tien (tung loai & tat ca)");
            System.out.println("8. Tinh trung binh don gia Sach Tham Khao");
            System.out.println("9. Xuat Sach Giao Khoa theo Nha Xuat Ban");
            System.out.println("10. Ghi danh sach vao file " + FILE_NAME);
            System.out.println("11. Doc danh sach tu file " + FILE_NAME);
            System.out.println("0. Thoat");
            System.out.print("Chon chuc nang: ");

            try {
                chon = Integer.parseInt(sc.nextLine());

                switch (chon) {
                    case 1:
                        System.out.println("--- THEM SACH GIAO KHOA ---");
                        System.out.print("Ma sach: "); String ma1 = sc.nextLine();
                        System.out.print("Tieu de: "); String td1 = sc.nextLine();
                        System.out.print("Tac gia: "); String tg1 = sc.nextLine();
                        System.out.print("Nam xuat ban: "); int nam1 = Integer.parseInt(sc.nextLine());
                        System.out.print("Don gia: "); double gia1 = Double.parseDouble(sc.nextLine());
                        System.out.print("So luong: "); int sl1 = Integer.parseInt(sc.nextLine());
                        System.out.print("Nha xuat ban: "); String nxb1 = sc.nextLine();
                        System.out.print("Tinh trang (moi/cu): "); String tt = sc.nextLine();

                        ds.themSach(new SachGiaoKhoa(ma1, td1, tg1, nam1, gia1, sl1, nxb1, tt));
                        System.out.println("=> Them Sach Giao Khoa thanh cong!");
                        break;

                    case 2:
                        System.out.println("--- THEM SACH THAM KHAO ---");
                        System.out.print("Ma sach: "); String ma2 = sc.nextLine();
                        System.out.print("Tieu de: "); String td2 = sc.nextLine();
                        System.out.print("Tac gia: "); String tg2 = sc.nextLine();
                        System.out.print("Nam xuat ban: "); int nam2 = Integer.parseInt(sc.nextLine());
                        System.out.print("Don gia: "); double gia2 = Double.parseDouble(sc.nextLine());
                        System.out.print("So luong: "); int sl2 = Integer.parseInt(sc.nextLine());
                        System.out.print("Nha xuat ban: "); String nxb2 = sc.nextLine();
                        System.out.print("Thue: "); double thue = Double.parseDouble(sc.nextLine());

                        ds.themSach(new SachThamKhao(ma2, td2, tg2, nam2, gia2, sl2, nxb2, thue));
                        System.out.println("=> Them Sach Tham Khao thanh cong!");
                        break;

                    case 3:
                        ds.hienThiTatCa();
                        break;

                    case 4:
                        System.out.print("Nhap ma sach can tim: ");
                        String maTim = sc.nextLine();
                        Sach sTim = ds.timKiemSach(maTim);
                        System.out.println("=> Tim thay: " + sTim.toString());
                        break;

                    case 5:
                        System.out.print("Nhap ma sach can sua: ");
                        String maSua = sc.nextLine();
                        System.out.print("Tieu de moi: "); String tdMoi = sc.nextLine();
                        System.out.print("Tac gia moi: "); String tgMoi = sc.nextLine();
                        System.out.print("Nam XB moi: "); int namMoi = Integer.parseInt(sc.nextLine());
                        System.out.print("Don gia moi: "); double giaMoi = Double.parseDouble(sc.nextLine());
                        System.out.print("So luong moi: "); int slMoi = Integer.parseInt(sc.nextLine());
                        System.out.print("Nha xuat ban moi: "); String nxbMoi = sc.nextLine();

                        ds.suaSach(maSua, tdMoi, tgMoi, namMoi, giaMoi, slMoi, nxbMoi);
                        System.out.println("=> Cap nhat thanh cong!");
                        break;

                    case 6:
                        System.out.print("Nhap ma sach can xoa: ");
                        String maXoa = sc.nextLine();
                        ds.xoaSach(maXoa);
                        System.out.println("=> Da xoa sach co ma: " + maXoa);
                        break;

                    case 7:
                        ds.thongKeTongTien();
                        break;

                    case 8:
                        double tb = ds.tinhTrungBinhDonGiaSTK();
                        System.out.printf("Trung binh don gia Sach Tham Khao: %,.0f VND\n", tb);
                        break;

                    case 9:
                        System.out.print("Nhap ten Nha Xuat Ban: ");
                        String nxbTim = sc.nextLine();
                        ds.xuatSGKTheoNXB(nxbTim);
                        break;

                    case 10:
                        ds.ghiFile(FILE_NAME);
                        System.out.println("=> Da ghi du lieu vao file " + FILE_NAME + " thanh cong!");
                        break;

                    case 11:
                        ds.docFile(FILE_NAME);
                        ds.hienThiTatCa();
                        break;

                    case 0:
                        System.out.println("Da thoat chuong trinh!");
                        break;

                    default:
                        System.out.println("Lua chon khong hop le!");
                }
            } catch (NumberFormatException e) {
                System.out.println("Loi nhap lieu: Vui long nhap dung dinh dang so!");
            } catch (IllegalArgumentException e) {
                System.out.println("Loi du lieu khong hop le: " + e.getMessage());
            } catch (BookNotFoundException e) {
                System.out.println("Loi tim kiem: " + e.getMessage());
            } catch (IOException e) {
                System.out.println("Loi doc/ghi file: " + e.getMessage());
            }
        } while (chon != 0);

        sc.close();
    }
}

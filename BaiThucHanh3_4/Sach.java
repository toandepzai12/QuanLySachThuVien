package BaiThucHanh3_4;

import java.util.Scanner;

public class Sach {
    private String maSach;
    private String tenSach;
    private String tacGia;
    private double giaBan;
    private int soLuong;

    public Sach() {
    }

    public Sach(String maSach, String tenSach, String tacGia, double giaBan, int soLuong) {
        this.maSach = maSach;
        this.tenSach = tenSach;
        this.tacGia = tacGia;
        this.giaBan = giaBan;
        this.soLuong = soLuong;
    }

    public void nhapThongTin() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap ma sach: ");
        maSach = sc.nextLine();
        System.out.print("Nhap ten sach: ");
        tenSach = sc.nextLine();
        System.out.print("Nhap tac gia: ");
        tacGia = sc.nextLine();
        System.out.print("Nhap gia ban: ");
        giaBan = Double.parseDouble(sc.nextLine());
        System.out.print("Nhap so luong: ");
        soLuong = Integer.parseInt(sc.nextLine());
    }

    public void hienThiThongTin() {
        System.out.println("Ma sach: " + maSach
                + " | Ten sach: " + tenSach
                + " | Tac gia: " + tacGia
                + " | Gia ban: " + giaBan
                + " | So luong: " + soLuong);
    }

    public static void main(String[] args) {
        Sach s1 = new Sach();
        s1.nhapThongTin();
        s1.hienThiThongTin();
    }
}

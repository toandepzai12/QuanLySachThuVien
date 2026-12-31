package BTT5;

import java.util.Scanner;

public class BTT5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Dung mang co dinh de luu toi da 100 cuon sach cho Tuan 5
        String[] dsMa = new String[100];
        String[] dsTen = new String[100];
        double[] dsGia = new double[100];
        int[] dsSoLuong = new int[100];
        int tongSachDaNhap = 0;

        int chon;
        // Bai 3: Menu lap den khi chon Thoat
        do {
            System.out.println("\n===== MENU QUAN LY SACH (TUAN 5) =====");
            System.out.println("1. Nhap n sach");
            System.out.println("2. Tinh tong so luong va tong gia tri sach");
            System.out.println("3. Tim sach theo ma");
            System.out.println("0. Thoat");
            System.out.print("Chon chuc nang: ");
            chon = sc.nextInt();
            sc.nextLine(); // Xoa bo dem Enter

            switch (chon) {
                case 1:
                    // Bai 1: Nhap n sach bang vong lap
                    System.out.print("Nhap so luong dau sach muon them (n): ");
                    int n = sc.nextInt();
                    sc.nextLine();

                    for (int i = 0; i < n; i++) {
                        System.out.println("--- Nhap sach thu " + (tongSachDaNhap + 1) + " ---");
                        System.out.print("Ma sach: ");
                        dsMa[tongSachDaNhap] = sc.nextLine();

                        System.out.print("Ten sach: ");
                        dsTen[tongSachDaNhap] = sc.nextLine();

                        System.out.print("Don gia: ");
                        dsGia[tongSachDaNhap] = sc.nextDouble();

                        System.out.print("So luong: ");
                        dsSoLuong[tongSachDaNhap] = sc.nextInt();
                        sc.nextLine();

                        tongSachDaNhap++;
                    }
                    System.out.println("=> Da nhap thanh cong " + n + " sach!");
                    break;

                case 2:
                    // Bai 2: Tinh tong so luong va tong gia tri sach
                    int tongSL = 0;
                    double tongGiaTri = 0;
                    for (int i = 0; i < tongSachDaNhap; i++) {
                        tongSL += dsSoLuong[i];
                        tongGiaTri += dsGia[i] * dsSoLuong[i];
                    }
                    System.out.println("Tong so luong sach trong kho: " + tongSL);
                    System.out.printf("Tong gia tri sach: %,.0f VND\n", tongGiaTri);
                    break;

                case 3:
                    // Bai 4: Tim sach theo ma
                    System.out.print("Nhap ma sach can tim: ");
                    String maTim = sc.nextLine();
                    boolean timThay = false;

                    for (int i = 0; i < tongSachDaNhap; i++) {
                        if (dsMa[i].equalsIgnoreCase(maTim)) {
                            System.out.println("=> Tim thay sach:");
                            System.out.printf("Ma: %s | Ten: %s | Gia: %,.0f VND | SL: %d\n",
                                    dsMa[i], dsTen[i], dsGia[i], dsSoLuong[i]);
                            timThay = true;
                            break;
                        }
                    }
                    if (!timThay) {
                        System.out.println("=> Khong tim thay sach co ma: " + maTim);
                    }
                    break;

                case 0:
                    System.out.println("Da thoat chuong trinh!");
                    break;

                default:
                    System.out.println("Lua chon khong hop le, vui long chon lai!");
            }
        } while (chon != 0);

        sc.close();
    }
}

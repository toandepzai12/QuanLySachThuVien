package BTT6;

import java.util.ArrayList;
import java.util.Scanner;

public class BTT6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Bai 3: ArrayList<String> danhSachSach (luu chuoi dang: ma|ten|gia|soLuong)
        ArrayList<String> danhSachSach = new ArrayList<>();
        // Bai 2: ArrayList<String> luu ma sach
        ArrayList<String> danhSachMa = new ArrayList<>();

        int chon;
        // Bai 4: Menu hoan chinh
        do {
            System.out.println("\n===== MENU QUAN LY SACH (TUAN 6) =====");
            System.out.println("1. Them sach");
            System.out.println("2. Hien thi sach");
            System.out.println("3. Tim sach");
            System.out.println("4. Xoa sach");
            System.out.println("5. Sua sach");
            System.out.println("6. Tinh tong so luong");
            System.out.println("7. Tinh tong gia tri");
            System.out.println("8. Thoat");
            System.out.println("9. [Bai 1] Nhap mang soLuong 5 cuon sach (Tong & Max)");
            System.out.print("Chon chuc nang: ");
            chon = sc.nextInt();
            sc.nextLine();

            switch (chon) {
                case 1: // Them sach
                    System.out.print("Nhap ma sach: ");
                    String ma = sc.nextLine();
                    System.out.print("Nhap ten sach: ");
                    String ten = sc.nextLine();
                    System.out.print("Nhap don gia: ");
                    double gia = sc.nextDouble();
                    System.out.print("Nhap so luong: ");
                    int sl = sc.nextInt();
                    sc.nextLine();

                    danhSachMa.add(ma);
                    danhSachSach.add(ma + "|" + ten + "|" + gia + "|" + sl);
                    System.out.println("=> Da them sach thanh cong!");
                    break;

                case 2: // Hien thi sach
                    if (danhSachSach.isEmpty()) {
                        System.out.println("Danh sach rong!");
                    } else {
                        System.out.println("--- DANH SACH SACH ---");
                        for (String s : danhSachSach) {
                            String[] p = s.split("\\|");
                            System.out.printf("Ma: %s | Ten: %s | Gia: %,.0f VND | SL: %s\n",
                                    p[0], p[1], Double.parseDouble(p[2]), p[3]);
                        }
                    }
                    break;

                case 3: // Tim sach theo ma
                    System.out.print("Nhap ma sach can tim: ");
                    String maTim = sc.nextLine();
                    boolean thay = false;
                    for (String s : danhSachSach) {
                        String[] p = s.split("\\|");
                        if (p[0].equalsIgnoreCase(maTim)) {
                            System.out.printf("=> Tim thay: Ma: %s | Ten: %s | Gia: %,.0f VND | SL: %s\n",
                                    p[0], p[1], Double.parseDouble(p[2]), p[3]);
                            thay = true;
                            break;
                        }
                    }
                    if (!thay) System.out.println("=> Khong tim thay sach co ma: " + maTim);
                    break;

                case 4: // Xoa sach theo ma
                    System.out.print("Nhap ma sach can xoa: ");
                    String maXoa = sc.nextLine();
                    int idxXoa = -1;
                    for (int i = 0; i < danhSachMa.size(); i++) {
                        if (danhSachMa.get(i).equalsIgnoreCase(maXoa)) {
                            idxXoa = i;
                            break;
                        }
                    }
                    if (idxXoa != -1) {
                        danhSachMa.remove(idxXoa);
                        danhSachSach.remove(idxXoa);
                        System.out.println("=> Da xoa sach co ma: " + maXoa);
                    } else {
                        System.out.println("=> Khong tim thay ma sach de xoa!");
                    }
                    break;

                case 5: // Sua sach theo ma
                    System.out.print("Nhap ma sach can sua: ");
                    String maSua = sc.nextLine();
                    int idxSua = -1;
                    for (int i = 0; i < danhSachMa.size(); i++) {
                        if (danhSachMa.get(i).equalsIgnoreCase(maSua)) {
                            idxSua = i;
                            break;
                        }
                    }
                    if (idxSua != -1) {
                        System.out.print("Nhap ten sach moi: ");
                        String tenMoi = sc.nextLine();
                        System.out.print("Nhap don gia moi: ");
                        double giaMoi = sc.nextDouble();
                        System.out.print("Nhap so luong moi: ");
                        int slMoi = sc.nextInt();
                        sc.nextLine();

                        danhSachSach.set(idxSua, maSua + "|" + tenMoi + "|" + giaMoi + "|" + slMoi);
                        System.out.println("=> Da cap nhat thong tin sach!");
                    } else {
                        System.out.println("=> Khong tim thay ma sach de sua!");
                    }
                    break;

                case 6: // Tinh tong so luong
                    int tongSL = 0;
                    for (String s : danhSachSach) {
                        String[] p = s.split("\\|");
                        tongSL += Integer.parseInt(p[3]);
                    }
                    System.out.println("Tong so luong sach: " + tongSL);
                    break;

                case 7: // Tinh tong gia tri
                    double tongGiaTri = 0;
                    for (String s : danhSachSach) {
                        String[] p = s.split("\\|");
                        tongGiaTri += Double.parseDouble(p[2]) * Integer.parseInt(p[3]);
                    }
                    System.out.printf("Tong gia tri sach: %,.0f VND\n", tongGiaTri);
                    break;

                case 8:
                    System.out.println("Da thoat chuong trinh!");
                    break;

                case 9: // Bai 1: Mang int[] soLuong cua 5 cuon sach
                    int[] soLuong = new int[5];
                    int tongMang = 0;
                    int maxSL = Integer.MIN_VALUE;

                    System.out.println("--- Nhap so luong cua 5 cuon sach ---");
                    for (int i = 0; i < 5; i++) {
                        System.out.print("So luong sach thu " + (i + 1) + ": ");
                        soLuong[i] = sc.nextInt();
                        tongMang += soLuong[i];
                        if (soLuong[i] > maxSL) {
                            maxSL = soLuong[i];
                        }
                    }
                    sc.nextLine();

                    System.out.print("Cac so luong vua nhap: ");
                    for (int x : soLuong) {
                        System.out.print(x + " ");
                    }
                    System.out.println("\nTong so luong: " + tongMang);
                    System.out.println("So luong lon nhat: " + maxSL);
                    break;

                default:
                    System.out.println("Lua chon khong hop le!");
            }
        } while (chon != 8);

        sc.close();
    }
}

package BaiThucHanh5_6;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> danhSachSach = new ArrayList<>();

        System.out.print("Nhap so luong ten sach can them: ");
        int n = Integer.parseInt(scanner.nextLine());

        for (int i = 0; i < n; i++) {
            System.out.print("Nhap ten sach thu " + (i + 1) + ": ");
            String tenSach = scanner.nextLine();
            danhSachSach.add(tenSach);
        }

        System.out.println("\n=== DANH SACH SACH TUAN 5 - 6 ===");
        for (int i = 0; i < danhSachSach.size(); i++) {
            System.out.println((i + 1) + ". " + danhSachSach.get(i));
        }

        scanner.close();
    }
}

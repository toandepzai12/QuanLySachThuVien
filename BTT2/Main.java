package BTT2;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Nhap ho va ten: ");
        String hoTen = scanner.nextLine();

        // Neu nguoi dung bo trong thi mac dinh lay ho ten cua ban
        if (hoTen.trim().isEmpty()) {
            hoTen = "Le Dang Dinh Toan";
        }

        System.out.println("Ho va ten cua ban la: " + hoTen);

        scanner.close();
    }
}

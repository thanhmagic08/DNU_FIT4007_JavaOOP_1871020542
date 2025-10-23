import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Nhập 3 cạnh của tam giác
        System.out.print("Nhập cạnh a: ");
        double a = sc.nextDouble();

        System.out.print("Nhập cạnh b: ");
        double b = sc.nextDouble();

        System.out.print("Nhập cạnh c: ");
        double c = sc.nextDouble();

        // Kiểm tra điều kiện tam giác hợp lệ
        if (a + b > c && a + c > b && b + c > a) {
            // Tính chu vi
            double chuVi = a + b + c;

            // Tính nửa chu vi
            double p = chuVi / 2;

            // Áp dụng công thức Heron tính diện tích
            double dienTich = Math.sqrt(p * (p - a) * (p - b) * (p - c));

            // In kết quả
            System.out.println("Chu vi tam giác là: " + chuVi);
            System.out.println("Diện tích tam giác là: " + dienTich);
        } else {
            System.out.println("Ba cạnh không tạo thành tam giác hợp lệ!");
        }

        sc.close();
    }
}

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Nhập chiều dài và chiều rộng
        System.out.print("Nhập chiều dài hình chữ nhật: ");
        double dai = sc.nextDouble();

        System.out.print("Nhập chiều rộng hình chữ nhật: ");
        double rong = sc.nextDouble();

        // Tính chu vi và diện tích
        double chuVi = 2 * (dai + rong);
        double dienTich = dai * rong;

        // In kết quả
        System.out.println("Chu vi hình chữ nhật là: " + chuVi);
        System.out.println("Diện tích hình chữ nhật là: " + dienTich);

        sc.close();
    }
}

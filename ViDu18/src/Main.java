import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập cạnh a: ");
        double a = sc.nextDouble();
        System.out.print("Nhập cạnh b: ");
        double b = sc.nextDouble();
        System.out.print("Nhập cạnh c: ");
        double c = sc.nextDouble();

        if (a > 0 && b > 0 && c > 0 && a + b > c && a + c > b && b + c > a)
            System.out.println("Ba cạnh này tạo thành tam giác.");
        else
            System.out.println("Ba cạnh này không tạo thành tam giác.");

        sc.close();
    }
}

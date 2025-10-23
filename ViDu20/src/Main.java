import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập số thực a: ");
        double a = sc.nextDouble();

        if (a == (int)a)
            System.out.println(a + " là số nguyên.");
        else
            System.out.println(a + " không phải là số nguyên.");

        sc.close();
    }
}

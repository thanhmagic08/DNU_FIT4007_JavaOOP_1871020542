import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhập tuổi của bạn tính đến năm 2023: ");
        int tuoi = sc.nextInt();

        int namSinh = 2023 - tuoi;

        System.out.println("Năm sinh của bạn là: " + namSinh);

        sc.close();
    }
}

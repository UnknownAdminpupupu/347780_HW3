import java.util.Scanner;

public class Sample3_16 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("請輸入一個整數");

        String str = scanner.nextLine();
        int num = Integer.parseInt(str);

        System.out.printf("您輸入的數字是: %d\n", num);
        scanner.close();
    }
}
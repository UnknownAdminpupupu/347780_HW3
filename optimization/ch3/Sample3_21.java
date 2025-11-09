import java.util.Scanner;

public class Sample3_21 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("請輸入兩個整數");

        int num1 = scanner.nextInt();
        int num2 = scanner.nextInt();

        int ans = Math.max(num1, num2);

        System.out.printf("%d與%d中較大的是%d\n", num1, num2, ans);
        scanner.close();
    }
}
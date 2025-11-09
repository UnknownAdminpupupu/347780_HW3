import java.util.Scanner;

public class Sample2_2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("請輸入整數");

        int num = scanner.nextInt();

        if (num == 1) {
            System.out.println("輸入的是1");
            System.out.println("選擇的是1");
        }

        System.out.println("結束處理");
        scanner.close();
    }
}
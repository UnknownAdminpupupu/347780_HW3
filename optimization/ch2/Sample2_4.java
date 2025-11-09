import java.util.Scanner;

public class Sample2_4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("請輸入整數");

        int num = scanner.nextInt();

        if (num == 1) {
            System.out.println("輸入的是1");
        } else if (num == 2) {
            System.out.println("輸入的是2");
        } else {
            System.out.println("請輸入1或2");
        }
        scanner.close();
    }
}
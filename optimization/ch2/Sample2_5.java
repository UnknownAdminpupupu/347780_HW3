import java.util.Scanner;

public class Sample2_5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("請輸入整數");

        int num = scanner.nextInt();

        switch (num) {
            case 1:
                System.out.println("輸入的是1");
                break;
            case 2:
                System.out.println("輸入的是2");
                break;
            default:
                System.out.println("請輸入1或2");
                break;
        }
        scanner.close();
    }
}
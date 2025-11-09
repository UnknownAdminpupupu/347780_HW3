import java.util.Scanner;

public class Sample2_8 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("請問要選哪條路線?");
        System.out.println("請輸入整數");

        int res = scanner.nextInt();
        char ans = (res == 1) ? 'A' : 'B';

        System.out.println("選擇了" + ans + "路線");
        scanner.close();
    }
}
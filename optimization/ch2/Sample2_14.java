import java.util.Scanner;

public class Sample2_14 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("要跳過第幾次的處理呢?(1-10)");

        int res = scanner.nextInt();

        for (int i = 1; i <= 10; i++) {
            if (i == res) {
                continue;
            }
            System.out.printf("第%d次的處理。\n", i);
        }
        scanner.close();
    }
}
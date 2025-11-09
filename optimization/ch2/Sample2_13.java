import java.util.Scanner;

public class Sample2_13 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("請問要在第幾次處理結束迴圈呢?(1-10)");

        int res = scanner.nextInt();

        for (int i = 1; i <= 10; i++) {
            System.out.printf("第%d次的處理。\n", i);
            if (i == res) {
                break;
            }
        }
        scanner.close();
    }
}
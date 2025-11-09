import java.util.Scanner;
import java.util.Arrays;
import java.util.Collections;

public class Sample2_21 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("請輸入5個人的分數");

        Integer[] test = new Integer[5];
        for (int i = 0; i < test.length; i++) {
            test[i] = scanner.nextInt();
        }

        Arrays.sort(test, Collections.reverseOrder());

        for (int i = 0; i < test.length; i++) {
            System.out.printf("第%d名的分數是%d\n", (i + 1), test[i]);
        }
        scanner.close();
    }
}
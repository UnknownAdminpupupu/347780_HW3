import java.util.Scanner;

public class Sample3_17 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("請輸入英文字串 (例如 Hello):");
        
        String str = scanner.next();

        char ch1 = str.charAt(0);
        char ch2 = str.charAt(1);
        int len = str.length();

        System.out.printf("%s 的第一個字元是 %c\n", str, ch1);
        System.out.printf("%s 的第二個字元是 %c\n", str, ch2);
        System.out.printf("%s 的長度是 %d\n", str, len);
        
        scanner.close();
    }
}
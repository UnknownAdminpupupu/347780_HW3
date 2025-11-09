import java.util.Scanner;

public class Sample3_18 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("請輸入英文字母");
        
        String str = scanner.nextLine();

        String stru = str.toUpperCase();
        String strl = str.toLowerCase();

        System.out.printf("轉換成大寫時為: %s\n", stru);
        System.out.printf("轉換成小寫時為: %s\n", strl);
        
        scanner.close();
    }
}
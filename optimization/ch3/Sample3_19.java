import java.util.Scanner;

public class Sample3_19 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("請輸入字串");
        String str1 = scanner.nextLine();

        System.out.println("請輸入要檢索的文字");
        String str2 = scanner.nextLine();
        
        char ch = str2.charAt(0);
        int num = str1.indexOf(ch);

        if (num != -1) {
            System.out.printf("在「%s」中，「%c」是第 %d 個字。\n", str1, ch, (num + 1));
        } else {
            System.out.printf("在「%s」中，沒有找到「%c」這個字。\n", str1, ch);
        }
        
        scanner.close();
    }
}
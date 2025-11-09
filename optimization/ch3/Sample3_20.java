import java.util.Scanner;

public class Sample3_20 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("請輸入字串。");
        String str1 = scanner.nextLine();

        System.out.println("請輸入要新增的字串。");
        String str2 = scanner.nextLine();

        StringBuilder sb = new StringBuilder(str1);
        sb.append(str2);

        System.out.printf("在「%s」後新增「%s」的話，就會變成「%s」。\n", str1, str2, sb.toString());
        
        scanner.close();
    }
}
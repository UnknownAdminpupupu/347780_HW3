public class Sample2_22 {
    public static void main(String[] args) {
        int[][] test = new int[2][5];
        
        test[0][0] = 80;
        test[0][1] = 60;
        test[0][2] = 22;
        test[0][3] = 50;
        test[0][4] = 75;
        test[1][0] = 90;
        test[1][1] = 55;
        test[1][2] = 68;
        test[1][3] = 72;
        
        for (int i = 0; i < test[0].length; i++) {
            System.out.printf("第%d個人的國語分數是%d分\n", (i + 1), test[0][i]);
            System.out.printf("第%d個人的數學分數是%d分\n", (i + 1), test[1][i]);
        }
    }
}
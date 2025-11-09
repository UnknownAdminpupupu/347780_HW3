public class Sample2_17 {
    public static void main(String[] args) {
        int[] test = new int[5];
        
        test[0] = 80;
        test[1] = 60;
        test[2] = 22;
        test[3] = 50;
        test[4] = 75;

        for (int i = 0; i < test.length; i++) {
            System.out.printf("第%d個人的分數是%d分\n", (i + 1), test[i]);
        }
    }
}
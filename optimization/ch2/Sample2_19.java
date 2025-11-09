public class Sample2_19 {
    public static void main(String[] args) {
        int[] test = {80, 60, 22, 50, 75};

        for (int i = 0; i < test.length; i++) {
            System.out.printf("第%d個人的分數是%d分\n", (i + 1), test[i]);
        }
        
        System.out.printf("考試人數為%d人\n", test.length);
    }
}
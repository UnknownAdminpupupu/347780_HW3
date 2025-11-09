public class Sample3_8 {
    public static void main(String[] args) {
        Car car1 = new Car();
        car1.setCar(1234, 20.5);

        int number = car1.getNum();
        double gasoline = car1.getGas();

        System.out.println("調查樣品車時得知");
        System.out.printf("車號是%d, 汽油量是%.1f\n", number, gasoline);
    }
}
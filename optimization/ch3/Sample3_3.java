public class Sample3_3 {
    public static void main(String[] args) {
        Car car1 = new Car();
        car1.setCar(1234, 20.5);
        
        Car car2 = new Car();
        car2.setCar(2345, 30.5);

        System.out.println("--- car1 資料 ---");
        car1.show();
        System.out.println("--- car2 資料 ---");
        car2.show();
    }
}
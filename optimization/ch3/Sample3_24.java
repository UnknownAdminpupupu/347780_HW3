public class Sample3_24 {
    public static void main(String[] args) {
        Car[] cars = new Car[3];

        for (int i = 0; i < cars.length; i++) {
            cars[i] = new Car(); 
        }

        cars[0].setCar(1234, 20.5);
        cars[1].setCar(2345, 30.5);
        cars[2].setCar(3456, 40.5);

        for (Car car : cars) {
            car.show();
            System.out.println("---");
        }
    }
}
public class Sample3_9 {
    public static void main(String[] args) {
        Car car1 = new Car();
        
        car1.setCar(1234, 20.5); 
        car1.show();
        
        System.out.println("嘗試指定不正確的汽油量(-10.0)");
        car1.setCar(1234, -10.0); 
        
        car1.show();
    }
}
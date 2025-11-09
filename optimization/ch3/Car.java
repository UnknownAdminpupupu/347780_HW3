public class Car {
    
    private int num;
    private double gas;
    private String name;
    
    public static int sum = 0; 

    public Car() {
        this(0, 0.0, "沒有名稱");
    }

    public Car(int n, double g) {
        this(n, g, "沒有名稱"); 
    }
    
    public Car(int n, double g, String nm) {
        this.num = n;
        this.gas = g;
        this.name = nm;
        sum++; 
        System.out.printf("生產了車號為%d, 汽油量為%.1f, 車名為%s的車子。\n", num, gas, name);
    }

    public void setCar(int n) {
        this.num = n;
        System.out.printf("將車號設為%d\n", this.num);
    }

    public void setCar(double g) {
        if (g > 0 && g < 100) {
            this.gas = g;
            System.out.printf("將汽油量設為%.1f\n", this.gas);
        } else {
            System.out.printf("%.1f 不是正確的汽油量，無法變更。\n", g);
        }
    }

    public void setCar(int n, double g) {
        if (g > 0 && g < 100) {
            this.num = n;
            this.gas = g;
            System.out.printf("將車號設為%d, 汽油量設為%.1f\n", this.num, this.gas);
        } else {
            System.out.printf("%.1f 不是正確的汽油量，無法變更。\n", g);
        }
    }
    
    public void setName(String nm) {
        this.name = nm;
        System.out.printf("將車名設為%s\n", this.name);
    }

    public int getNum() {
        System.out.println("調查車號");
        return this.num;
    }

    public double getGas() {
        System.out.println("調查汽油量");
        return this.gas;
    }

    public void show() {
        System.out.printf("車號是%d\n", this.num);
        System.out.printf("汽油量是%.1f\n", this.gas);
        System.out.printf("車名是%s\n", this.name);
    }

    public void showCar() {
        System.out.println("開始顯示車子資料");
        this.show(); 
    }
    
    public static void showSum() {
        System.out.printf("車子總共有%d台\n", sum);
    }
}
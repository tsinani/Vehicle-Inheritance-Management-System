public class Main {
    public static void main(String[] args) {


        car c= new car();
        c.brand = "BYD";
        System.out.println(c.brand);
        c.start();
        c.driver();
        System.out.println("---------------------");


        Bike b = new Bike();
        b.brand = "Yamaha";
        System.out.println(b.brand);
        b.start();
        b.ride();

    }
}
public class Main {


    public static void main(String[] args) {

        Servicable c = new Car("Toyota", 2020, 20000, 4);
        c.performService();
        Servicable b = new Bus("Toyota", 2023, 120000, 30);
        b.performService();
        new FleetApp().run();
    }
}
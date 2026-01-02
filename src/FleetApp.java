import java.util.ArrayList;
import java.util.Scanner;

public class FleetApp {
    private ArrayList<Vehicle> Vehicles ;
    private Scanner scanner;
    private boolean meanning = true;

    FleetApp() {
        Vehicles= new ArrayList<>();
        scanner = new Scanner(System.in);
    }
    private void Menu () {
        System.out.println("\n Fleet Management System");
        System.out.println("1. Print all vehicles ");
        System.out.println("2. Add new car ");
        System.out.println("3. Add new bus");
        System.out.println("4. Show total yearly insurance fees");
        System.out.println("5. Show vehicles older than N years");
        System.out.println("6.Perform service for all vehicles");
        System.out.println("7. Quit");


    }
    public void run() {
        while (meanning) {
            Menu();
            int choice = ReadInt();
            switch (choice) {
                case 1:
                    PrintAllVehicles();
                    break;
                case 2:
                    AddNewCar();
                    break;
                case 3:
                    AddNewBus();
                    break;
                case 4:
                    ShowTotalYearlyInsuranceFees();
                    break;
                case 5:
                    ShowVehiclesOlderThanNYears();
                    break;
                case 6:
                    PerformServiceForAllVehicles();
                    break;
                case 7:
                    Quit();
                    break;
                default:
                    System.out.println("Please, input correct number");
                    break;
            }


        }
    }
    private void PrintAllVehicles(){
        if (Vehicles.isEmpty()) {
            System.out.println("No vehicles in the fleet");

        }
        else {
            for (Vehicle v : Vehicles) {
                System.out.println(v);
            }
        }

    }
    private void AddNewCar() {
        System.out.print("Model: ");
        String model = scanner.nextLine();

        System.out.print("Year: ");
        int year = ReadInt();

        System.out.print("Base price: ");
        double price = ReadDouble();

        System.out.print("Number of doors: ");
        int doors = ReadInt();

        Vehicles.add(new Car(model, year, price, doors));}
    private void AddNewBus() {
        System.out.print("Model: ");
        String model = scanner.nextLine();

        System.out.print("Year: ");
        int year = ReadInt();

        System.out.print("Base price: ");
        double price = ReadDouble();

        System.out.print("Passenger capacity: ");
        int passenger_capacity = ReadInt();

        Vehicles.add(new Bus(model, year, price, passenger_capacity));
    }
    private void ShowTotalYearlyInsuranceFees() {
        double total = 0;
        for ( Vehicle v : Vehicles) {
            total += v.calculateInsuranceFee();
        }
        System.out.println("Total="+total);
    }
    private void ShowVehiclesOlderThanNYears() {
        System.out.println("N years: ");
        int n = ReadInt();
        for (Vehicle v : Vehicles) {
            if (v.getAge(java.time.Year.now().getValue())>n) {
                System.out.println(v);
            }
        }
    }
    private void PerformServiceForAllVehicles() {
        for (Vehicle v : Vehicles) {
            if ( v instanceof Servicable s ) {
                s.performService();
            }
        }
    }
    private void Quit() {
        meanning = false ;

    }
    private int ReadInt() {
        while (!scanner.hasNextInt()) {
            scanner.nextLine();
        }
        int value_int = scanner.nextInt();
        scanner.nextLine();
        return value_int;
    }
    private double ReadDouble() {
        while (!scanner.hasNextDouble()) {
            scanner.nextLine();
        }
        double value_double = scanner.nextDouble();
        scanner.nextLine();
        return value_double;
    }

}
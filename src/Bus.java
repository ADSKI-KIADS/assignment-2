public class Bus extends Vehicle implements Servicable {
    private int passengerCapacity;

    public Bus(String model, int year, double basePrice, int passengerCapacity) {
        super(model, year, basePrice);
        setPassengerCapacity(passengerCapacity);
    }

    public int getPassengerCapacity() {
        return passengerCapacity;
    }

    public void setPassengerCapacity(int passengerCapacity) {
        this.passengerCapacity = passengerCapacity;
    }


    @Override
    public double calculateInsuranceFee() {
        return getBasePrice() * 3 - getAge(java.time.Year.now().getValue()) * 1500;
    }
    @Override
    public void performService() {
        System.out.println("Services for bus : change oil, cleaning and repair");
    }
    @Override
    public int getServiceIntervalKm(){
        return 15000;
    }
}
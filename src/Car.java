public class Car extends Vehicle implements Servicable{
   private int numberOfDoors;
   public Car (String model, int year, double basePrice,int numberOfDoors) {
       super(model, year, basePrice);
       setNumberOfDoors(numberOfDoors);
   }

    public int getNumberOfDoors() {
        return numberOfDoors;
    }

    public void setNumberOfDoors(int numberOfDoors) {
        if (numberOfDoors > 0) {
            this.numberOfDoors = numberOfDoors;
        }
    }
    @Override
    public double calculateInsuranceFee(){
       return getBasePrice()*2 - getAge(java.time.Year.now().getValue()) * 1000 ;
    }
    @Override
    public void performService() {
       System.out.println("Car service: cleaning and oil change");
    }
    @Override
    public int getServiceIntervalKm(){
       return 5000;
    }
}

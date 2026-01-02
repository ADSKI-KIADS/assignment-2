public abstract class Vehicle{
    protected int id;
    protected static int idGen = 1;
    protected String model;
    protected int year;
    protected double basePrice;
    public Vehicle(String model, int year, double basePrice) {

        this.id=idGen++;
        setModel(model);
        setYear(year);
        setBasePrice(basePrice);

    }

    public int getId() {
        return id;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        if ((model!=null)&& !model.isEmpty()) {
            this.model = model;
        }

    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        if ((year > 1900) && (year < 2026)) {
            this.year = year;
        }
    }

    public double getBasePrice() {
        return basePrice;
    }

    public void setBasePrice(double basePrice) {
        if (basePrice > 0) {
            this.basePrice = basePrice;
        }
    }
    public int getAge(int currentYear) {
        return currentYear-year;
    }


    @Override
    public String toString() {
        return "Vehicle{" +
                "id=" + id +
                ", model='" + model + '\'' +
                ", year=" + year +
                ", basePrice=" + basePrice +
                '}';
    }
    public abstract double calculateInsuranceFee();

}
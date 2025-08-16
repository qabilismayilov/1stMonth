package cardealer;

public class car {

    private static int  nextId = 1;
    private int id;
    private String brand;
    private String model;
    private int year;
    private double engineVolume;
    private double price;


    public car( String brand, String model, int year, double engineVolume, double price) {
        if (price <= 0){
            throw new IllegalArgumentException("Qiymet musbet olmalidir. ");
        }

        this.id = nextId++;
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.price = price;
        this.engineVolume = engineVolume;
    }


    public int getId() {
        return id;
    }

    public String getBrand() {
        return brand;
    }
    public String getModel(){
        return model;
    }

    public int getYear(){
        return year;
    }

    public double getEngineVolume(){
        return engineVolume;
    }

    public double getPrice(){
        return price;
    }

}

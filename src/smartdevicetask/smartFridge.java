package smartdevicetask;

public class smartFridge extends SmartDevices {
public smartFridge(String brand, String model, boolean isOnline){
    super(brand, model, isOnline);

}

    @Override
    void connectTowifi() {
        super.connectTowifi();
    }


    @Override
    void disconect() {
        super.disconect();
    }


    void showTemperature (){
        System.out.println(brand + " " + model + "Soyuducu məhsulların siyahısını sinxronlaşdırır");
    }
}




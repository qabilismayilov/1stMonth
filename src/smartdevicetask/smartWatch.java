package smartdevicetask;

public class smartWatch extends SmartDevices{
    public smartWatch(String brand, String model, boolean isOnline ) {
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
    void trackheartrate(){
        System.out.println(brand + " " + model + "Saat artıq məlumat toplayır");

    }
}

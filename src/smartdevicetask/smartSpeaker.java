package smartdevicetask;

public class smartSpeaker extends SmartDevices{
 public smartSpeaker(String brand, String model, boolean isOnline){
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



    void playMusic (){
        System.out.println(brand + " " + model + " Səsgücləndirici musiqi yayımlamağa hazırdır");

    }
}

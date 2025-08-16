package smartdevicetask;

import java.io.StringBufferInputStream;

public class SmartDevices {

    String brand;
    String model;
    boolean isOnline;


    public SmartDevices(String brand, String model, boolean isOnline) {
        this.brand = brand;
        this.model = model;
        this.isOnline = isOnline;

    }

    void connectTowifi() {
        isOnline = true;
        System.out.println(brand + " " + model + " internete qosuldu");
    }

    void disconect() {
        isOnline = false;
        System.out.println(brand + " " + model + "internet yoxdur");

    }
}


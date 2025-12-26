package azaz.ikrame.Adapter;

import azaz.ikrame.Computer.HDMI;
import azaz.ikrame.Computer.VGA;

public class HdmiVgaAdapter implements VGA {
    //pattern adapter
    private HDMI hdmiDevice;
    @Override
    public void print(String message) {
        System.out.println("=========== Adapter converts VGA to HDMI ===============");
        byte[] data= message.getBytes();
        hdmiDevice.view(data);
        System.out.println("=========== Adapter converts VGA to HDMI ===============");
    }

    public void setHdmiDevice(HDMI hdmiDevice) {
        this.hdmiDevice = hdmiDevice;
    }
}

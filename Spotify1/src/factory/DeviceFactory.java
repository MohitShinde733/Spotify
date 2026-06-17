package factory;
import device.AudioOutputDeviceInterface;
import device.BluetoothSpeakerAdapter;
import device.HeadPhoneAdapter;
import device.WiredSpeakerAdapter;
import external.BluetoothSpeaker;
import external.HeadPhone;
import external.WiredSpeaker;
import enums.DeviceType;

public class DeviceFactory 
{
    public static AudioOutputDeviceInterface getDevice(DeviceType deviceType) 
    {
        if (deviceType == null) 
        {
            return null;
        }
        if (deviceType == DeviceType.BLUETOOTH) 
        {
            return new BluetoothSpeakerAdapter(new BluetoothSpeaker());
        } 
        else if (deviceType == DeviceType.WIRED) 
        {
            return new WiredSpeakerAdapter(new WiredSpeaker());
        } 
        else if (deviceType == DeviceType.HEADPHONE) 
        {
            return new HeadPhoneAdapter(new HeadPhone());
        }
        return null;
    }
    
}

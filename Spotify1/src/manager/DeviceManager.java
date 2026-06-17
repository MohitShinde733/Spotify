package manager;
import device.AudioOutputDeviceInterface;
import factory.DeviceFactory;
import enums.DeviceType;
public class DeviceManager 
{
    static DeviceManager instance;
    private AudioOutputDeviceInterface currentOutputDevice;
    private DeviceManager()
    {
        // this.instance = instance;
    }
    
    public static DeviceManager getInstance()
    {
        if(instance == null)
        {
            instance = new DeviceManager();
        }
        return instance;
    }

    public void connectDevice(DeviceType devicetype)
    {
        currentOutputDevice = DeviceFactory.getDevice(devicetype);

        System.out.println("Connected to " + devicetype + " device.");
    }

    public AudioOutputDeviceInterface getCurrentOutputDevice() 
    {
        if (currentOutputDevice == null) 
        {
            throw new RuntimeException("No audio output device connected.");
        }
        return currentOutputDevice;
    }

    public boolean isDeviceConnected() 
    {
        return currentOutputDevice != null;
    }
    
}

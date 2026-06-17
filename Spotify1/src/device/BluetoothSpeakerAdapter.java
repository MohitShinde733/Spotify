package device;

import external.BluetoothSpeaker;
import model.Song;
public class BluetoothSpeakerAdapter implements AudioOutputDeviceInterface 
{
    private BluetoothSpeaker bluetoothSpeaker;

    public BluetoothSpeakerAdapter(BluetoothSpeaker bluetoothSpeaker) 
    {
        this.bluetoothSpeaker = bluetoothSpeaker;
    }

    @Override
    public void play(Song song) 
    {
        String songFilePath = song.getFilePath();
        bluetoothSpeaker.playSong(songFilePath);
    }
}
package device;
import external.HeadPhone;
import model.Song;

public class HeadPhoneAdapter implements AudioOutputDeviceInterface
{
    private HeadPhone headPhone;

    public HeadPhoneAdapter(HeadPhone headPhone) 
    {
        this.headPhone = headPhone;
    }

    @Override
    public void play(Song song) 
    {
        headPhone.playSong(song.getFilePath());
    }

    
}

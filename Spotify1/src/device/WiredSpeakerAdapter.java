package device;

import external.WiredSpeaker;
import model.Song;

public class WiredSpeakerAdapter implements AudioOutputDeviceInterface 
{
    private WiredSpeaker wiredSpeaker;

    public WiredSpeakerAdapter(WiredSpeaker wiredSpeaker) 
    {
        this.wiredSpeaker = wiredSpeaker;
    }

    @Override
    public void play(Song song) 
    {
        wiredSpeaker.playSong(song.getFilePath());
    }
}

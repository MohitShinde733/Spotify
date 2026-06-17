package core;

import model.Song;
import device.AudioOutputDeviceInterface;

public class AudioEngine 
{
    Song currentSong;
    boolean isPaused;

    public AudioEngine() 
    {
        currentSong = null;
        isPaused = false;
    }

    public String getCurrentSongTitle() 
    {
        return this.currentSong != null ? this.currentSong.getName() : "No song is currently playing.";
    }

    public boolean isSongPaused() 
    {
        return isPaused;
    }


    public void play(Song song, AudioOutputDeviceInterface device) 
    {
        if(song == null) 
        {
            throw new RuntimeException("Cannot play a null song.");
        }

        if(song==currentSong && isPaused) 
        {
            isPaused = false;
            System.out.println("Resuming song: " + song.getName());
            device.play(song);
            return;
        } 

        currentSong = song;
        isPaused = false;
        System.out.println("Playing song: " + song.getName());
        device.play(song);
    }

    public void pause() 
    {
        if(currentSong == null) 
        {
            throw new RuntimeException("No song is currently playing to pause.");
        }

        if(isPaused) 
        {
            throw new RuntimeException("Song is already paused.");
        }

        isPaused = true;
        System.out.println("Pausing song: " + currentSong.getName());
    }

}

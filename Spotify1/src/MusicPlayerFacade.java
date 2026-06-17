import core.AudioEngine;
import device.AudioOutputDeviceInterface;
import enums.DeviceType;
import enums.PlayStartegyType;
import manager.DeviceManager;
import manager.PlaylistManager;
import model.Playlist;
import model.Song;
import startegies.PlayingStartegyInterface;
import manager.StartegyManager;


public class MusicPlayerFacade 
{
    private static MusicPlayerFacade instance = null;
    private AudioEngine audioEngine;
    private Playlist loadedPlaylist;
    private PlayingStartegyInterface playStrategy;

    private MusicPlayerFacade() {
        loadedPlaylist = null;
        playStrategy = null;
        audioEngine = new AudioEngine();
    }

    public static synchronized MusicPlayerFacade getInstance() {
        if (instance == null) {
            instance = new MusicPlayerFacade();
        }
        return instance;
    }

    public void connectDevice(DeviceType deviceType) {
        DeviceManager.getInstance().connectDevice(deviceType);
    }

    public void setPlayStrategy(PlayStartegyType strategyType) 
    {
        playStrategy = StartegyManager.getInstance().getStrategy(strategyType);
    }

    public void loadPlaylist(String name) {
        loadedPlaylist = PlaylistManager.getInstance().getPlaylistByName(name);
        if (playStrategy == null) {
            throw new RuntimeException("Play strategy not set before loading.");
        }
        playStrategy.setPlaylist(loadedPlaylist);
    }

    public void playSong(Song song) {
        if (!DeviceManager.getInstance().isDeviceConnected()) {
            throw new RuntimeException("No audio device connected.");
        }
        AudioOutputDeviceInterface device = DeviceManager.getInstance().getCurrentOutputDevice();
        audioEngine.play(song, device);
    }

    public void pauseSong(Song song) {
        if (!audioEngine.getCurrentSongTitle().equals(song.getName())) {
            throw new RuntimeException("Cannot pause \"" + song.getName() + "\"; not currently playing.");
        }
        audioEngine.pause();
    }

    public void playAllTracks() {
        if (loadedPlaylist == null) {
            throw new RuntimeException("No playlist loaded.");
        }
        while (playStrategy.hasNext()) {
            Song nextSong = playStrategy.next();
            AudioOutputDeviceInterface device = DeviceManager.getInstance().getCurrentOutputDevice();
            audioEngine.play(nextSong, device);
        }
        System.out.println("Completed playlist: " + loadedPlaylist.getName());
    }

    public void playNextTrack() {
        if (loadedPlaylist == null) {
            throw new RuntimeException("No playlist loaded.");
        }
        if (playStrategy.hasNext()) {
            Song nextSong = playStrategy.next();
            AudioOutputDeviceInterface device = DeviceManager.getInstance().getCurrentOutputDevice();
            audioEngine.play(nextSong, device);
        } else {
            System.out.println("Completed playlist: " + loadedPlaylist.getName());
        }
    }

    public void playPreviousTrack() {
        if (loadedPlaylist == null) {
            throw new RuntimeException("No playlist loaded.");
        }
        if (playStrategy.hasPrevious()) {
            Song prevSong = playStrategy.previous();
            AudioOutputDeviceInterface device = DeviceManager.getInstance().getCurrentOutputDevice();
            audioEngine.play(prevSong, device);
        } else {
            System.out.println("Completed playlist: " + loadedPlaylist.getName());
        }
    }

    public void enqueueNext(Song song) {
        playStrategy.addNextSong(song);
    }
    
}

package model;

import java.util.ArrayList;
import java.util.List;

public class Playlist 
{
    private String name;
    private List<Song> songs;

    public Playlist(String name) 
    {
        this.name = name;
        this.songs = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public List<Song> getSongs() {
        return songs;
    }

    public void addSongToPlaylist(Song song) 
    {
        if(song==null)
        {
            throw new IllegalArgumentException("Song cannot be null");
        }
        songs.add(song);
    }

    public void removeSongFromPlaylist(Song song) {
        songs.remove(song);
    }
    
}

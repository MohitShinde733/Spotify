package startegies;
import java.util.Random;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

import model.Playlist;
import model.Song;

public class RandomPlayingStrategy implements PlayingStartegyInterface 
{
    private Playlist currentPlaylist;
    private List<Song> remainingSongs;
    private Stack<Song> history;
    private Random random;

    public RandomPlayingStrategy() 
    {
        currentPlaylist = null;
        random = new Random();
    }

    public void setPlaylist(Playlist playlist) 
    {
        currentPlaylist = playlist;
        if (currentPlaylist == null || currentPlaylist.getSongs().isEmpty()) return;

        remainingSongs = new ArrayList<>(currentPlaylist.getSongs());
        history = new Stack<>();
    }

    public Song next() 
    {
        if (currentPlaylist == null || currentPlaylist.getSongs().isEmpty()) {
            throw new RuntimeException("No playlist loaded or playlist is empty.");
        }
        if (remainingSongs.isEmpty()) {
            throw new RuntimeException("No songs left to play");
        }

        int idx = random.nextInt(remainingSongs.size());
        Song selectedSong = remainingSongs.get(idx);

        // Remove the selectedSong from the list. (Swap and pop to remove in O(1))
        int lastIndex = remainingSongs.size() - 1;
        remainingSongs.set(idx, remainingSongs.get(lastIndex));
        remainingSongs.remove(lastIndex);

        history.push(selectedSong);
        return selectedSong;
    }

    public Song previous() 
    {
        if (history.isEmpty()) 
        {
            throw new RuntimeException("No previous song available.");
        }

        Song song = history.pop();
        return song;
    }

    public boolean hasNext() 
    {
        return currentPlaylist != null && !remainingSongs.isEmpty();
    }

    // Next in Loop
    

    public boolean hasPrevious() 
    {
        return history.size() > 0;
    }

    public void addNextSong(Song song) 
    {
        if (currentPlaylist == null) 
        {
            throw new RuntimeException("No playlist is set.");
        }
        currentPlaylist.addSongToPlaylist(song);
        remainingSongs.add(song);
    }
    
}
    


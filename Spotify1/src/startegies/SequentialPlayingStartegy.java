package startegies;
import model.Playlist;
import model.Song;
public class SequentialPlayingStartegy implements PlayingStartegyInterface
{
    
    private Playlist currentPlaylist;
    private int currentIndex;

    public SequentialPlayingStartegy() 
    {
        this.currentPlaylist = null;
        this.currentIndex = -1;
    }

    public void setPlaylist(Playlist playlist) 
    {
        this.currentPlaylist = playlist;
        this.currentIndex = -1;
    }

    public boolean hasNext() 
    {
        return currentPlaylist != null && currentIndex < currentPlaylist.getSongs().size() - 1;
    }

    public boolean hasPrevious() 
    {
        return currentPlaylist != null && currentIndex > 0;
    }

    public Song next() 
    {
        if (!hasNext()) 
        {
            throw new IllegalStateException("No more songs in the playlist.");
        }
        currentIndex++;
        return currentPlaylist.getSongs().get(currentIndex);
    }

    public Song previous() 
    {
        if (!hasPrevious()) 
        {
            throw new IllegalStateException("No previous song in the playlist.");
        }
        currentIndex--;
        return currentPlaylist.getSongs().get(currentIndex);
    }

    public void addNextSong(Song song) 
    {
        if (currentPlaylist == null) 
        {
            throw new IllegalStateException("No playlist is set.");
        }
        currentPlaylist.addSongToPlaylist(song);
    }

}

package startegies;
import model.Playlist;
import model.Song;
public interface PlayingStartegyInterface 
{
    void setPlaylist(Playlist playlist);
    Song next();
    Song previous();
    boolean hasNext();  
    boolean hasPrevious(); 
    void addNextSong(Song song);
    
}

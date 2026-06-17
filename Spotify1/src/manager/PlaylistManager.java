package manager;
import java.util.ArrayList;
import java.util.List;
import model.Playlist;
import model.Song;
public class PlaylistManager 
{
    private String name;
    private static PlaylistManager instance;
    private List<Playlist> playlists;

    private PlaylistManager() 
    {
        this.playlists = new ArrayList<>();
    }

    public static PlaylistManager getInstance() 
    {
        if (instance == null) 
        {
            instance = new PlaylistManager();
        }
        return instance;
    }

    public void createPlaylist(String name) 
    {
        if(playlists.stream().anyMatch(p -> p.getName().equals(name)))
        {
            throw new IllegalArgumentException("Playlist with the same name already exists.");
        }
        playlists.add(new Playlist(name));
        System.out.println("Playlist '" + name + "' created successfully.");
    }

    public void deletePlaylist(String name) 
    {
        Playlist playlistToDelete = playlists.stream()
                .filter(p -> p.getName().equals(name))
                .findFirst()
                .orElseThrow(() -> 
                new IllegalArgumentException("Playlist not found: " + name));
        playlists.remove(playlistToDelete);
        System.out.println("Playlist '" + name + "' deleted successfully.");
    }
    
    public void addSongToPlaylist(String playlistName, Song song) 
    {
        Playlist playlist = playlists.stream()
                .filter(p -> p.getName().equals(playlistName))
                .findFirst()
                .orElseThrow(() -> 
                new IllegalArgumentException("Playlist not found: " + playlistName));
        playlist.addSongToPlaylist(song);
        System.out.println("Song '" + song.getName() + "' added to playlist '" + playlistName + "'.");
    }

    public Playlist getPlaylistByName(String name) 
    {
        return playlists.stream()
                .filter(p -> p.getName().equals(name))
                .findFirst()
                .orElseThrow(() -> 
                new IllegalArgumentException("Playlist not found: " + name));
    }
}

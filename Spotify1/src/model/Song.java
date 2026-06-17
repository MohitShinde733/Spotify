package model;

public class Song 
{
    private String name;
    private String artist;
    private String filePath; // Path to the song file

    public Song(String name, String artist, String filePath) {
        this.name = name;
        this.artist = artist;
        this.filePath = filePath;
    }

    public String getName() 
    {
        return name;
    }

    public String getArtist() {
        return artist;
    }

    public String getFilePath() {
        return filePath ;
    }
}
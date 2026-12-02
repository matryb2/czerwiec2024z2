package com.example.czerwiec2024z2;

public class Album {
    public int id;
    public String artist;
    public String album;
    public int songsNumber;
    public int year;
    public long downloadNumber;
    public Album(int id, String artist, String album, int songsNumber, int year, long downloadNumber) {
        this.id = id;
        this.artist = artist;
        this.album = album;
        this.songsNumber = songsNumber;
        this.year = year;
        this.downloadNumber = downloadNumber;
    }
}

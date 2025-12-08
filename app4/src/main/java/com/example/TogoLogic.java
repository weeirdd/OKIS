package com.example;

import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;

import javax.sound.sampled.Clip;

public class TogoLogic {
    private ArrayList<File> tracks = new ArrayList<>();
    private int currentTrackIndex = -1;
    private boolean isPlaying = false;
    private HashSet<String> favorites = new HashSet<>();
    private Clip clip;

    public boolean isPlaying() { return isPlaying; }
    public int getCurrentTrackIndex() { return currentTrackIndex; }

    public void addTrack(File track) { tracks.add(track); }
    public void addToFavorites() {
        if (currentTrackIndex >= 0 && currentTrackIndex < tracks.size()) {
            favorites.add(tracks.get(currentTrackIndex).getName());
        }
    }

    public void playPause() {
        if (tracks.isEmpty()) return;
        if (currentTrackIndex == -1) currentTrackIndex = 0;
        isPlaying = !isPlaying;
    }

    public void nextTrack() {
        if (tracks.isEmpty()) return;
        currentTrackIndex = (currentTrackIndex + 1) % tracks.size();
    }

    public void previousTrack() {
        if (tracks.isEmpty()) return;
        currentTrackIndex = (currentTrackIndex - 1 + tracks.size()) % tracks.size();
    }

    public void playTrack(int index) {
        if (index < 0 || index >= tracks.size()) throw new IndexOutOfBoundsException();
        currentTrackIndex = index;
        isPlaying = true;
    }
}

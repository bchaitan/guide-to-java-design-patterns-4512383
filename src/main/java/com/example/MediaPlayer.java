package com.example;

public class MediaPlayer {
    private PlayerState mediaPlayerState;

    public MediaPlayer() {
        this.mediaPlayerState = new PausedState();
    }

    public void setMediaPlayerState(PlayerState mediaPlayerState) {
        this.mediaPlayerState = mediaPlayerState;
    }

    public void pressButton() {
        mediaPlayerState.pressButton(this);
        
    }

    public void play() {
        System.out.println("Playing");
        System.out.println("Displaying pause icon");
    }

    public void pause() {
        System.out.println("Paused");
        System.out.println("Displaying play icon");
    }

}

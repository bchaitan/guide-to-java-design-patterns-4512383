package com.example;

public class PlayingState implements PlayerState {

  

  public void pressButton(MediaPlayer mediaPlayer) {
    // Implementation of pressButton
    mediaPlayer.setMediaPlayerState(new PausedState());
    mediaPlayer.pause();
    
  }

}

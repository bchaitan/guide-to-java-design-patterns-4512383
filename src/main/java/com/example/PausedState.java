package com.example;

public class PausedState implements PlayerState {
  
  
  public void pressButton(MediaPlayer mediaPlayer) {
      
      mediaPlayer.setMediaPlayerState(new PlayingState());
      mediaPlayer.play();
  }
}

package com.example;
import java.util.ArrayList;
import java.util.List;
public class LightCommandExecutor {
  private List<LightCommand> commands;
  public LightCommandExecutor() {
      this.commands = new ArrayList<>();
  }

  public void addCommand(LightCommand command) {
      this.commands.add(command);
  }

  

  public void executeAndClearCommands() {
    for (LightCommand command : commands) {
      command.execute();
      
    }
    commands.clear();
  }

  
}
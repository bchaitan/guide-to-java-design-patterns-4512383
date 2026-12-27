package com.example;

public class App {

    public static void main(String[] args) {
        var light = new Light();
        light.isOn();
        LightCommandExecutor executor = new LightCommandExecutor();
        executor.addCommand(new TurnOnLightCommand(light));
        executor.addCommand(new TurnOffLightCommand(light));
        executor.executeAndClearCommands();
    }

}

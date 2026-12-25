package com.example;

import java.util.HashMap;
import java.util.Map;

public class FlowerFlyweight {
  private static final Map<String, Flower> flowersMap = new HashMap<>();
  public static Flower getFlower(String type) {
    return flowersMap.computeIfAbsent(type, t -> new Flower(t));
  }

}

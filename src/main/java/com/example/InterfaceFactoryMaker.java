package com.example;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

public class InterfaceFactoryMaker {

  static Map<String, Supplier<UserInterfaceFactory>> factories = 
    Map.of(
      "blue", BlueUserInterfaceFactory::new,
      "red", RedUserInterfaceFactory::new
    );
  
  public static UserInterfaceFactory getFactory(String type) {
    type = type.toLowerCase();
    if (!factories.containsKey(type)) {
      throw new IllegalArgumentException("Unknown factory type: " + type);
    }
    return factories.get(type).get();
  }
}

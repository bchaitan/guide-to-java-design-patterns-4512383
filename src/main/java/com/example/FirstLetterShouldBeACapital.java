package com.example;

public class FirstLetterShouldBeACapital implements Expression {
  @Override
  public String interpret(String context) {
    if(!Character.isUpperCase(context.charAt(0))) {
      return context.substring(0, 1).toUpperCase() + context.substring(1);
    } else {
      return context;
    }
      
    }
}

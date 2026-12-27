package com.example;

public class SentenceShouldEndWithAPeriod implements Expression {

  FirstLetterShouldBeACapital firstLetterShouldBeACapital = new FirstLetterShouldBeACapital();
  @Override
  public String interpret(String context) {
      if (!context.endsWith(".")) {
        context = context + ".";
      }
      return firstLetterShouldBeACapital.interpret(context);
  }

}

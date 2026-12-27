package com.example;

import java.util.Iterator;

public class CountryIterator implements Iterator<Country>{

  private Inventory inventory;
  private int index;

  public CountryIterator(Inventory inventory) {
    this.inventory = inventory;
    this.index = 0;
  }

  @Override
  public boolean hasNext() {
    var countries = inventory.getCountries();
    while (index < countries.length
        && countries[index].getName().toLowerCase().startsWith("n")) {
      index++;
    }
    return index < countries.length;
  }

  @Override
  public Country next() {
    if (!hasNext()) {
      throw new java.util.NoSuchElementException();
    }
    return inventory.getCountries()[index++];
  }
}

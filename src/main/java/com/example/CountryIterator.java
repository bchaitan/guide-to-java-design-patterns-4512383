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
    return index < inventory.getCountries().length;
  }

  @Override
  public Country next() {
    if (hasNext()) {
      var country = inventory.getCountries()[index++];
      if (!country.getName().toLowerCase().startsWith("n")) {
        return country;
      }else {
        return next();
      }
    }else {
    throw new java.util.NoSuchElementException();
    }
  }
}

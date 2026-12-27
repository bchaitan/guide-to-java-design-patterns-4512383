package com.example;

import java.util.Iterator;

public class Inventory implements Iterable<Country>{

  private Country[] countries;
  
  public Inventory(Country[] countries) {
    this.countries = countries;
  }
  @Override
  public Iterator<Country> iterator() {
    return new CountryIterator(this);
  }

  public Country[] getCountries() {
    return countries;
  }

}

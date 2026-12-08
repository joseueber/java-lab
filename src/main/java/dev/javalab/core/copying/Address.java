package dev.javalab.core.copying;

public class Address {
  private String city;
  private String street;

  public Address(String city, String street) {
    this.city = city;
    this.street = street;
  }

  public void setCity(String city) {
    this.city = city;
  }

  public void setStreet(String street) {
    this.street = street;
  }

  public String getCity() {
    return this.city;
  }

  public String getStreet() {
    return this.street;
  }
}

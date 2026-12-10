package dev.javalab.core.equality;

import java.math.BigDecimal;
import java.util.Objects;

public class Product {
  private final String code;
  private String name;
  private BigDecimal price;
  private Double stock;

  public Product(String code, String name, BigDecimal price, Double stock) {
    this.code = Objects.requireNonNull(code);
    this.name = name;
    this.price = price;
    this.stock = stock;
  }

  public String getCode() {
    return code;
  }

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public BigDecimal getPrice() {
    return price;
  }

  public void setPrice(BigDecimal price) {
    this.price = price;
  }

  public Double getStock() {
    return stock;
  }

  public void setStock(Double stock) {
    this.stock = stock;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (o == null) return false;
    if (getClass() != o.getClass()) return false;
    Product product = (Product) o;
    return Objects.equals(getCode(), product.getCode());
  }

  @Override
  public int hashCode() {
    return Objects.hashCode(getCode());
  }

  @Override
  public String toString() {
    return "Product{"
        + "code='"
        + code
        + '\''
        + ", name='"
        + name
        + '\''
        + ", price="
        + price
        + ", stock="
        + stock
        + '}';
  }
}

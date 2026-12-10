package dev.javalab.core.equality;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigDecimal;
import org.junit.jupiter.api.Test;

public class ProductTest {
  @Test
  void shouldBeReflexive() {
    var product1 = new Product("P001", "Product one", new BigDecimal(100), 1.00);
    assertTrue(product1.equals(product1));
  }

  @Test
  void shouldBeSymmetric() {
    var product1 = new Product("P001", "Product one", new BigDecimal(100), 1.00);
    var product2 = new Product("P001", "Product one", new BigDecimal(100), 1.00);
    assertTrue(product1.equals(product2));
    assertTrue(product2.equals(product1));
  }

  @Test
  void shouldBeTransitive() {
    var product1 = new Product("P001", "Product one", new BigDecimal(100), 1.00);
    var product2 = new Product("P001", "Product one", new BigDecimal(100), 1.00);
    var product3 = new Product("P001", "Product one", new BigDecimal(100), 1.00);
    assertTrue(product1.equals(product2));
    assertTrue(product1.equals(product3));
    assertTrue(product2.equals(product1));
    assertTrue(product2.equals(product3));
    assertTrue(product3.equals(product1));
    assertTrue(product3.equals(product2));
  }

  @Test
  void shouldBeConsistent() {
    var product1 = new Product("P001", "Product one", new BigDecimal(100), 1.00);
    var product2 = new Product("P001", "Product one", new BigDecimal(100), 1.00);

    assertTrue(product1.equals(product2));
    assertTrue(product2.equals(product1));

    assertTrue(product1.equals(product2));
    assertTrue(product2.equals(product1));

    assertTrue(product1.equals(product2));
    assertTrue(product2.equals(product1));
  }

  @Test
  void shouldNotBeEqualToNull() {
    var product1 = new Product("P001", "Product one", new BigDecimal(100), 1.00);
    assertFalse(product1.equals(null));
  }

  @Test
  void shouldNotBeEqualToDifferentType() {
    var product1 = new Product("P001", "Product one", new BigDecimal(100), 1.00);
    var text = new String("text");
    assertFalse(product1.equals(text));
  }

  @Test
  void shouldNotBeEqualWhenCodesDiffer() {
    var product1 = new Product("P001", "Product one", new BigDecimal(100), 1.00);
    var product2 = new Product("P002", "Product one", new BigDecimal(100), 1.00);
    assertNotEquals(product1.getCode(), product2.getCode());
    assertFalse(product1.equals(product2));
  }

  @Test
  void shouldHaveSameHashWhenEqual() {
    var product1 = new Product("P001", "Product one", new BigDecimal(100), 1.00);
    var product2 = new Product("P001", "Product one", new BigDecimal(100), 1.00);
    assertTrue(product1.equals(product2));
    assertEquals(product1.hashCode(), product2.hashCode());
  }

  @Test
  void shouldAllowHashCollision() {
    var product1 = new Product("Aa", "Product one", new BigDecimal(100), 1.00);
    var product2 = new Product("BB", "Product one", new BigDecimal(100), 1.00);
    assertFalse(product1.equals(product2));
    assertEquals(product1.hashCode(), product2.hashCode());
  }

  @Test
  void shouldPreserveEqualityAndHashAfterMutation() {
    var product1 = new Product("P001", "Product one", new BigDecimal(100), 1.00);
    var product2 = new Product("P001", "Product one", new BigDecimal(100), 1.00);
    final var hashProduct1 = product1.hashCode();
    final var hashProduct2 = product2.hashCode();
    product2.setName("new name");
    product2.setStock(15.0);
    product2.setPrice(BigDecimal.valueOf(8046));
    assertTrue(product1.equals(product2));
    assertEquals(hashProduct1, product1.hashCode());
    assertEquals(hashProduct2, product2.hashCode());
    assertEquals("P001", product1.getCode());
    assertEquals("Product one", product1.getName());
    assertEquals(new BigDecimal(100), product1.getPrice());
    assertEquals(1.00, product1.getStock());
    assertEquals("P001", product2.getCode());
    assertEquals("new name", product2.getName());
    assertEquals(new BigDecimal(8046), product2.getPrice());
    assertEquals(15.0, product2.getStock());
  }

  @Test
  void shouldRejectNullCode() {
    assertThrows(
        NullPointerException.class,
        () -> new Product(null, "Product one", new BigDecimal(100), 1.00));
  }
}

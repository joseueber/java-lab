package dev.javalab.core.equality;

import java.math.BigDecimal;
import java.util.logging.Logger;

public class EqualityExperiment {
  private static final Logger LOGGER = Logger.getLogger(EqualityExperiment.class.getName());

  void main() {
    demonstrateIdentity();
    demonstrateLogicalEquality();
    demonstrateEqualityContract();
    demonstrateHashCodeContract();
    demonstrateMutability();
    demonstrateHashCollision();
  }

  private void demonstrateIdentity() {
    LOGGER.info("Identity verification");
    var product1 = new Product("P001", "Product one", new BigDecimal(100), 1.00);
    var product2 = product1;
    LOGGER.info("Product1: " + product1);
    LOGGER.info("Product2: " + product2);
    LOGGER.info("Product1 hash: " + product1.hashCode());
    LOGGER.info("Product2 hash: " + product2.hashCode());
    LOGGER.info("Product1 code: " + product1.getCode());
    LOGGER.info("Product2 code: " + product2.getCode());
    LOGGER.info("product1 == product2: " + (product1 == product2));
    LOGGER.info("product1 equals product2: " + (product1.equals(product2)));
  }

  private void demonstrateLogicalEquality() {
    LOGGER.info("Equality verification");
    var product1 = new Product("P001", "Product one", new BigDecimal(100), 1.00);
    var product2 = new Product("P001", "Product one", new BigDecimal(100), 1.00);
    var product3 = new Product("Aa", "Product one", new BigDecimal(100), 1.00);
    LOGGER.info("Product1: " + product1);
    LOGGER.info("Product2: " + product2);
    LOGGER.info("Product3: " + product3);
    LOGGER.info("Product1 hash: " + product1.hashCode());
    LOGGER.info("Product2 hash: " + product2.hashCode());
    LOGGER.info("Product3 hash: " + product3.hashCode());
    LOGGER.info("Product1 code: " + product1.getCode());
    LOGGER.info("Product2 code: " + product2.getCode());
    LOGGER.info("Product3 code: " + product3.getCode());
    LOGGER.info("product1 == product2: " + (product1 == product2));
    LOGGER.info("product1 equals product2: " + (product1.equals(product2)));
    LOGGER.info("product1 equals product3: " + (product1.equals(product3)));
  }

  private void demonstrateEqualityContract() {
    LOGGER.info("Equality contract verification");
    var product1 = new Product("P001", "Product one", new BigDecimal(100), 1.00);
    var product2 = new Product("P001", "Product one", new BigDecimal(100), 1.00);
    var product3 = new Product("Aa", "Product one", new BigDecimal(100), 1.00);
    var product4 = new Product("P001", "Product one", new BigDecimal(100), 1.00);

    LOGGER.info("Product1: " + product1);
    LOGGER.info("Product2: " + product2);
    LOGGER.info("Product3: " + product3);
    LOGGER.info("Product4: " + product4);

    LOGGER.info("product1 equals product1: " + (product1.equals(product1)));
    LOGGER.info("product1 equals product2: " + (product1.equals(product2)));
    LOGGER.info("product1 equals product4: " + (product1.equals(product4)));
    LOGGER.info("product2 equals product4: " + (product2.equals(product4)));
    LOGGER.info("product4 equals product2: " + (product4.equals(product2)));
    LOGGER.info("product4 equals product1: " + (product4.equals(product1)));
    LOGGER.info("product4 equals product1: " + (product4.equals(product1)));
    LOGGER.info("product4 equals product1: " + (product4.equals(product1)));
    LOGGER.info("product4 equals product1: " + (product4.equals(product1)));
    LOGGER.info("product4 equals product1: " + (product4.equals(product1)));
    LOGGER.info("product4 equals null: " + (product4.equals(null)));
  }

  private void demonstrateHashCodeContract() {
    LOGGER.info("HashCode Contract verification");
    var product1 = new Product("P001", "Product one", new BigDecimal(100), 1.00);
    var product2 = new Product("P001", "Product one", new BigDecimal(100), 1.00);
    LOGGER.info("Product1: " + product1);
    LOGGER.info("Product2: " + product2);
    LOGGER.info("Product1 hash: " + product1.hashCode());
    LOGGER.info("Product2 hash: " + product2.hashCode());
    LOGGER.info("Product1 code: " + product1.getCode());
    LOGGER.info("Product2 code: " + product2.getCode());
    LOGGER.info("product1 equals product2: " + (product1.equals(product2)));
  }

  private void demonstrateMutability() {
    LOGGER.info("Mutability verification");
    var product1 = new Product("P001", "Product one", new BigDecimal(100), 1.00);
    var product2 = new Product("P001", "Product one", new BigDecimal(100), 1.00);
    LOGGER.info("Product1: " + product1);
    LOGGER.info("Product2: " + product2);
    LOGGER.info("Product1 hash: " + product1.hashCode());
    LOGGER.info("Product2 hash: " + product2.hashCode());
    product2.setName("Arroz");
    product2.setStock(500.0);
    LOGGER.info("Product1: " + product1);
    LOGGER.info("Product2: " + product2);
    LOGGER.info("Product1 hash: " + product1.hashCode());
    LOGGER.info("Product2 hash: " + product2.hashCode());
    LOGGER.info("product1 equals product2: " + (product1.equals(product2)));
  }

  private void demonstrateHashCollision() {
    LOGGER.info("Hash Collision verification");
    var product1 = new Product("Aa", "Product one", new BigDecimal(100), 1.00);
    var product2 = new Product("BB", "Product one", new BigDecimal(100), 1.00);
    LOGGER.info("Product1: " + product1);
    LOGGER.info("Product2: " + product2);
    LOGGER.info("Product1 hash: " + product1.hashCode());
    LOGGER.info("Product2 hash: " + product2.hashCode());
    LOGGER.info("Product1 code: " + product1.getCode());
    LOGGER.info("Product2 code: " + product2.getCode());
    LOGGER.info("product1 equals product2: " + (product1.equals(product2)));
  }
}

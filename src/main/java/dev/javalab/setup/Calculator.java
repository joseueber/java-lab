package dev.javalab.setup;

import java.util.Locale;
import java.util.Optional;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Calculator {

  public int add(int a, int b) {
    return a + b;
  }

  public int subtract(int a, int b) {
    return a - b;
  }

  public int multiply(int a, int b) {
    return a * b;
  }

  public int divide(int a, int b) {
    if (b == 0) {
      throw new IllegalArgumentException("Cannot divide by zero");
    }

    return a / b;
  }

  void main() {
    Locale.setDefault(Locale.ENGLISH);
    var logger = Logger.getLogger(getClass().getName());
    var result = Optional.of(add(10, 5));

    result.ifPresent(r -> logger.log(Level.INFO, Integer.toString(r)));
  }
}

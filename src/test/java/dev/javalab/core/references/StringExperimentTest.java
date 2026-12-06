package dev.javalab.core.references;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertSame;

import org.junit.jupiter.api.Test;

public class StringExperimentTest {
  @Test
  void shouldVerifyLiteralIdentities() {
    var text1 = "Java";
    var text2 = "Java";
    assertSame(text1, text2);
  }

  @Test
  void shouldVerifyIdentitiesVersusEquality() {
    var text1 = "Java";
    var text2 = new String("Java");
    assertEquals(text1, text2);
    assertNotSame(text1, text2);
  }

  @Test
  void shouldVerifyImmutability() {
    var text1 = "Java";
    var text2 = text1.toUpperCase();
    assertEquals("Java", text1);
    assertEquals("JAVA", text2);
    assertNotSame(text1, text2);
  }

  @Test
  void shouldVerifyStringBuilderMutability() {
    var builder = new StringBuilder();
    builder.append("Java");
    var builder2 = builder;
    builder2.append(" Core");
    assertEquals("Java Core", builder.toString());
    assertEquals("Java Core", builder2.toString());
    assertSame(builder, builder2);
  }
}

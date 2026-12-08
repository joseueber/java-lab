package dev.javalab.core.references;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class ParameterPassingExperimentTest {

  private final ParameterPassingExperiment ppe = new ParameterPassingExperiment();

  @Test
  void shouldNotChangePrimitiveValue() {
    int number = 100;
    ppe.primitiveParameter(number);
    assertEquals(100, number);
  }

  @Test
  void shouldMutateOriginalObject() {
    var text = new StringBuilder("my test text");
    ppe.objectMutation(text);
    assertEquals("my test text mutation", text.toString());
  }

  @Test
  void shouldNotReassignOriginalReference() {
    var text = new StringBuilder("my test text");
    ppe.objectReassignment(text);
    assertEquals("my test text", text.toString());
  }

  @Test
  void shouldMutateBeforeReassignment() {
    var text = new StringBuilder("my test text");
    ppe.objectMutationAndReassignment(text);
    assertEquals("my test text new append", text.toString());
  }

  @Test
  void shouldNotChangeWrapperValue() {
    Integer number = 100;
    ppe.wrapperParameter(number);
    assertEquals(100, number);
  }
}

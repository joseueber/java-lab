package dev.javalab.core.copying;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertSame;

import org.junit.jupiter.api.Test;

public class CopyExperimentTest {

  @Test
  void shouldSharePersonReference() {
    var originalPerson =
        CopyExperiment.createOriginalPerson("Divinópolis", "Rua Mato Grosso", "José", 35);
    var copyPerson = originalPerson;
    copyPerson.setAge(22);
    assertSame(originalPerson, copyPerson);
    assertEquals(22, originalPerson.getAge());
    assertEquals(22, copyPerson.getAge());
  }

  @Test
  void shouldCreateNewPersonWithShallowCopy() {
    var originalPerson =
        CopyExperiment.createOriginalPerson("Divinópolis", "Rua Mato Grosso", "José", 35);
    var copyPerson = originalPerson.shallowCopy();
    assertEquals(originalPerson.getName(), copyPerson.getName());
    assertEquals(originalPerson.getAge(), copyPerson.getAge());
    assertNotSame(originalPerson, copyPerson);
  }

  @Test
  void shouldShareAddressWithShallowCopy() {
    var originalPerson =
        CopyExperiment.createOriginalPerson("Divinópolis", "Rua Mato Grosso", "José", 35);
    var copyPerson = originalPerson.shallowCopy();
    copyPerson.getAddress().setCity("bh");
    assertNotSame(originalPerson, copyPerson);
    assertEquals(originalPerson.getName(), copyPerson.getName());
    assertSame(originalPerson.getAddress(), copyPerson.getAddress());
    assertEquals("bh", originalPerson.getAddress().getCity());
    assertEquals("bh", copyPerson.getAddress().getCity());
  }

  @Test
  void shouldCreateIndependentAddressWithDeepCopy() {
    var originalPerson =
        CopyExperiment.createOriginalPerson("Divinópolis", "Rua Mato Grosso", "José", 35);
    var copyPerson = originalPerson.deepCopy();
    assertNotSame(originalPerson, copyPerson);
    assertEquals(originalPerson.getName(), copyPerson.getName());
    assertNotSame(originalPerson.getAddress(), copyPerson.getAddress());
    assertEquals(originalPerson.getAddress().getCity(), copyPerson.getAddress().getCity());
    assertEquals(originalPerson.getAddress().getStreet(), copyPerson.getAddress().getStreet());
    assertEquals(originalPerson.getAge(), copyPerson.getAge());
  }

  @Test
  void shouldNotMutateOriginalWithDeepCopy() {
    var originalPerson =
        CopyExperiment.createOriginalPerson("Divinópolis", "Rua Mato Grosso", "José", 35);
    var copyPerson = originalPerson.deepCopy();
    copyPerson.setName("Joaquim");
    copyPerson.setAge(80);
    copyPerson.getAddress().setCity("bh");
    copyPerson.getAddress().setStreet("Rua das Ostras");
    assertNotSame(originalPerson, copyPerson);
    assertNotSame(originalPerson.getAddress(), copyPerson.getAddress());
    assertEquals("Joaquim", copyPerson.getName());
    assertEquals(80, copyPerson.getAge());
    assertEquals("bh", copyPerson.getAddress().getCity());
    assertEquals("Rua das Ostras", copyPerson.getAddress().getStreet());
    assertEquals("José", originalPerson.getName());
    assertEquals(35, originalPerson.getAge());
    assertEquals("Divinópolis", originalPerson.getAddress().getCity());
    assertEquals("Rua Mato Grosso", originalPerson.getAddress().getStreet());
  }
}

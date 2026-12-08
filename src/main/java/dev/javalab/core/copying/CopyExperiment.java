package dev.javalab.core.copying;

import java.util.logging.Logger;

public class CopyExperiment {
  private static final String DEFAULT_CITY = "Divinópolis";
  private static final String DEFAULT_STREET = "Rua Mato Grosso";
  private static final String DEFAULT_NAME = "José";
  private static final int DEFAULT_AGE = 35;
  private static final Logger LOGGER = Logger.getLogger(CopyExperiment.class.getName());

  void main() {
    referenceCopy(DEFAULT_CITY, DEFAULT_STREET, DEFAULT_NAME, DEFAULT_AGE);
    shallowCopy(DEFAULT_CITY, DEFAULT_STREET, DEFAULT_NAME, DEFAULT_AGE);
    deepCopy(DEFAULT_CITY, DEFAULT_STREET, DEFAULT_NAME, DEFAULT_AGE);
  }

  private void deepCopy(String city, String street, String name, int age) {
    var personOriginal = createOriginalPerson(city, street, name, age);
    var personCopy = personOriginal.deepCopy();
    validateCopy(personOriginal, personCopy, "deep before alter state: ");
    personCopy.setName("Maria");
    personCopy.setAge(60);
    personCopy.getAddress().setStreet("Rua Maranhão");
    validateCopy(personOriginal, personCopy, "deep after alter state: ");
  }

  private void shallowCopy(String city, String street, String name, int age) {
    var personOriginal = createOriginalPerson(city, street, name, age);
    var personCopy = personOriginal.shallowCopy();
    validateCopy(personOriginal, personCopy, "shallow before alter state: ");
    personCopy.setName("Maria");
    personCopy.setAge(60);
    personCopy.getAddress().setStreet("Rua Maranhão");
    validateCopy(personOriginal, personCopy, "shallow after alter state: ");
  }

  private void referenceCopy(String city, String street, String name, int age) {
    var personOriginal = createOriginalPerson(city, street, name, age);
    var personCopy = personOriginal;
    validateCopy(personOriginal, personCopy, "reference before alter state: ");
    personCopy.setName("Maria");
    personCopy.setAge(60);
    personCopy.getAddress().setStreet("Rua Maranhão");
    validateCopy(personOriginal, personCopy, "reference after alter state: ");
  }

  private void validateCopy(Person original, Person copy, String copyMode) {
    var isSamePersonReference = original == copy;
    var isSamePersonEquals = original.equals(copy);
    var isSameNameReference = original.getName() == copy.getName();
    var isSameNameEquals = original.getName().equals(copy.getName());
    var isSameAgeValue = original.getAge() == copy.getAge();
    var isSameAddressReference = original.getAddress() == copy.getAddress();
    var isSameAddressEquals = original.getAddress().equals(copy.getAddress());
    var isSameAddressStreetReference =
        original.getAddress().getStreet() == copy.getAddress().getStreet();
    var isSameAddressStreetEquals =
        original.getAddress().getStreet().equals(copy.getAddress().getStreet());

    LOGGER.info(copyMode + "person == " + isSamePersonReference);
    LOGGER.info(copyMode + "person equals " + isSamePersonEquals);
    LOGGER.info(copyMode + "name == " + isSameNameReference);
    LOGGER.info(copyMode + "name equals " + isSameNameEquals);
    LOGGER.info(copyMode + "age == " + isSameAgeValue);
    LOGGER.info(copyMode + "address == " + isSameAddressReference);
    LOGGER.info(copyMode + "address equals " + isSameAddressEquals);
    LOGGER.info(copyMode + "address street == " + isSameAddressStreetReference);
    LOGGER.info(copyMode + "address street equals " + isSameAddressStreetEquals);
  }

  public static Person createOriginalPerson(String city, String street, String name, int age) {
    var address = new Address(city, street);
    return new Person(name, age, address);
  }
}

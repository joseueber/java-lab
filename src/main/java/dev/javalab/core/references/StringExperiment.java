package dev.javalab.core.references;

public class StringExperiment {
  void main() {
    var experiment1 = "Java";
    var experiment2 = "Java";
    var experiment3 = new String("Java");

    IO.println("1 == 2: " + (experiment1 == experiment2));
    IO.println("1 == 3: " + (experiment1 == experiment3));
    IO.println("2 == 3: " + (experiment2 == experiment3));

    IO.println("1 equals 2: " + experiment1.equals(experiment2));
    IO.println("1 equals 3: " + experiment1.equals(experiment3));
    IO.println("2 equals 3: " + experiment2.equals(experiment3));

    experiment1 = experiment1.toUpperCase();
    IO.println("1: " + experiment1);
    IO.println("2: " + experiment2);
    IO.println("3: " + experiment3);

    var builder = new StringBuilder();
    builder.append("Java");
    var builder2 = builder;
    builder2.append(" Core");

    IO.println("builder 1:" + builder.toString());
    IO.println("builder 2:" + builder2.toString());
  }
}

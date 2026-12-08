package dev.javalab.core.references;

import java.util.logging.Logger;

@SuppressWarnings({"java:S2629", "java:S4973", "java:S2129"})
public class StringExperiment {
  void main() {
    var logger = Logger.getLogger(getClass().getName());
    var experiment1 = "Java";
    var experiment2 = "Java";
    var experiment3 = new String("Java");

    logger.info("1 == 2: {0}" + (experiment1 == experiment2));
    logger.info("1 == 3: " + (experiment1 == experiment3));
    logger.info("2 == 3: " + (experiment2 == experiment3));

    logger.info("1 equals 2: " + experiment1.equals(experiment2));
    logger.info("1 equals 3: " + experiment1.equals(experiment3));
    logger.info("2 equals 3: " + experiment2.equals(experiment3));

    experiment1 = experiment1.toUpperCase();
    logger.info("1: " + experiment1);
    logger.info("2: " + experiment2);
    logger.info("3: " + experiment3);

    var builder = new StringBuilder();
    builder.append("Java");
    var builder2 = builder;
    builder2.append(" Core");

    logger.info("builder 1:" + builder.toString());
    logger.info("builder 2:" + builder2.toString());
  }
}

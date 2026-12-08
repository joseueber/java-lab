package dev.javalab.core.references;

import java.util.logging.Logger;

public class ParameterPassingExperiment {
  void main() {
    Logger logger = Logger.getLogger(getClass().getName());

    var x = 100;
    primitiveParameter(x);
    logger.info(Integer.toString(x));

    var text = new StringBuilder("test");
    objectMutation(text);
    logger.info(text.toString());

    var text2 = new StringBuilder("test");
    objectReassignment(text2);
    logger.info(text2.toString());

    var text3 = new StringBuilder("test");
    objectMutationAndReassignment(text3);
    logger.info(text3.toString());

    var y = Integer.valueOf(100);
    wrapperParameter(y);
    logger.info(Integer.toString(y));
  }

  void primitiveParameter(int number) {
    number = 300;
  }

  void objectMutation(StringBuilder text) {
    text.append(" mutation");
  }

  void objectReassignment(StringBuilder text) {
    text = new StringBuilder("reassignment");
    text.append(" test");
  }

  void objectMutationAndReassignment(StringBuilder text) {
    text.append(" new append");
    text = new StringBuilder("reassignment");
    text.append(" test");
  }

  void wrapperParameter(Integer number) {
    number = 500;
  }
}

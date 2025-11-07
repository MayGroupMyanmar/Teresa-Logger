package org.teresa.merit.utils.logging;

import static org.junit.Assert.*;

import org.junit.Test;

/**
 * TestTeresaLogger is a junit class that is to test several log methods of TeresaLogger
 *
 * <p>This class is a java test class and it is using junit 4 third library
 *
 * @since 1.0
 * @author Teresa's Daddy, Mr. Soe Min Htut
 */
public class TestTeresaLogger {

  @Test
  public void testLogNew() {

    TeresaLogger logger = new TeresaLogger();
    assertTrue("Line Number 21 must contain: ", logger.logNew().contains("21"));
  }

  @Test
  public void testLogContinue() {

    TeresaLogger logger = new TeresaLogger();
    assertTrue("Line Number 28 must contain: ", logger.logContinue().contains("28"));
  }
}

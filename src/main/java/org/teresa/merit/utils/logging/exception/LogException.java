package org.teresa.merit.utils.logging.exception;

import java.io.Serializable;

/**
 * LogException is a customized Exceptional class
 *
 * <p>This class would be used by TeresaLogger class.
 *
 * @since 1.0
 * @author Teresa's Daddy, Mr. Soe Min Htut
 */
public class LogException extends RuntimeException implements Serializable {

  private static final long serialVersionUID = 2487748704234098438L;

  public LogException(String message) {

    super(message);
  }
}

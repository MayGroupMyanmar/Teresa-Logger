package org.teresa.merit.utils.logging;

import org.teresa.merit.utils.logging.exception.LogException;

/**
 * TeresaLogger is the concrete class that provides several log methods
 *
 * <p>This class would serve as a main class of this package
 *
 * @since 1.0
 * @author Teresa's Daddy, Mr. Soe Min Htut
 */
public class TeresaLogger extends BaseLogger {

  private static final long serialVersionUID = -1470438316326466044L;

  @Override
  public String logNew() throws LogException {

    ste = getStackTraceElement();

    allLogStatement = "";

    return log();
  }

  @Override
  public String logNewBack() throws LogException {

    ste = getStackTraceElement();

    allLogStatement = "";

    return logBack();
  }

  @Override
  public String logContinue() throws LogException {

    ste = getStackTraceElement();

    return log();
  }

  @Override
  public String logContinueBack() throws LogException {

    ste = getStackTraceElement();

    return logBack();
  }

  @Override
  public String logNew(String message) throws LogException {

    ste = getStackTraceElement();

    allLogStatement = "";

    return log();
  }

  @Override
  public String logNewBack(String message) throws LogException {

    ste = getStackTraceElement();

    allLogStatement = "";

    return logBack(message);
  }

  @Override
  public String logContinue(String message) throws LogException {

    ste = getStackTraceElement();

    return log(message);
  }

  @Override
  public String logContinueBack(String message) throws LogException {

    ste = getStackTraceElement();

    return logBack(message);
  }

  @Override
  public String logNew(Exception exception) throws LogException {

    ste = getStackTraceElement();

    allLogStatement = "";

    return log(exception);
  }

  @Override
  public String logNewBack(Exception exception) throws LogException {

    ste = getStackTraceElement();

    allLogStatement = "";

    return logBack(exception);
  }

  @Override
  public String logContinue(Exception exception) throws LogException {

    ste = getStackTraceElement();

    return log(exception);
  }

  @Override
  public String logContinueBack(Exception exception) throws LogException {

    ste = getStackTraceElement();

    return logBack(exception);
  }

  @Override
  public String logNew(Exception exception, String message) throws LogException {

    ste = getStackTraceElement();

    allLogStatement = "";

    return log(exception, message);
  }

  @Override
  public String logNewBack(Exception exception, String message) throws LogException {

    ste = getStackTraceElement();

    allLogStatement = "";

    return logBack(exception, message);
  }

  @Override
  public String logContinue(Exception exception, String message) throws LogException {

    ste = getStackTraceElement();

    return log(exception, message);
  }

  @Override
  public String logContinueBack(Exception exception, String message) throws LogException {

    ste = getStackTraceElement();

    return logBack(exception, message);
  }

  @Override
  public String logHostTimeBack() throws LogException {

    return " ["
        + hostName //
        + " " //
        + systemDateTime //
        + "] ";
  }
}

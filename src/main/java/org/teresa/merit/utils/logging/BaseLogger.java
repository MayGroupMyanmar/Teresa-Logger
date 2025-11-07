package org.teresa.merit.utils.logging;

import java.io.File;
import java.io.PrintWriter;
import java.io.Serializable;
import java.io.StringWriter;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

import org.teresa.merit.utils.logging.exception.LogException;

/**
 * BaseLogger is the abstract class to make easier maintenance
 *
 * <p>This class would serve as a daddy class that would provide abstract methods which are
 * implemented by a concrete TeresaLogger class
 *
 * @since 1.0
 * @author Teresa's Daddy, Mr. Soe Min Htut
 */
abstract class BaseLogger implements Serializable {

  protected static final long serialVersionUID = 2487748704234098438L;

  protected String hostName;

  protected String systemDateTime;

  protected StackTraceElement ste;

  protected String allLogStatement;

  protected final String DATE_TIME_FORMATION = "yyyy-MM-dd HH:mm:ss";

  protected long currentMilliSecond = 0L;

  protected String systemDateTimeStamp = "";

  protected String filepathClassMethodLineNumber = "";

  protected String hostId = "";

  protected String logStatement = "";

  protected Logger logger;

  protected StringBuilder sb;

  protected StringWriter sw = new StringWriter();

  protected void commonLog() {

    logger = Logger.getLogger(ste.getClassName());

    currentMilliSecond = System.currentTimeMillis();

    systemDateTime =
        (new SimpleDateFormat(DATE_TIME_FORMATION).format(new Date(currentMilliSecond)));

    sb = new StringBuilder();
    sb.append("SystemDateTime(") //
        .append(DATE_TIME_FORMATION) //
        .append(" Millisecond)=") //
        .append(systemDateTime) //
        .append(" ") //
        .append(currentMilliSecond) //
    ;
    systemDateTimeStamp = sb.toString();

    sb = new StringBuilder();
    sb.append(System.getProperty("user.dir")) //
        .append(File.separatorChar) //
        .append(ste.getFileName()) //
        .append("(") //
        .append(ste.getClassName()) //
        .append(".") //
        .append(ste.getMethodName()) //
        .append(":") //
        .append(ste.getLineNumber()) //
        .append(")") //
    ;
    filepathClassMethodLineNumber = sb.toString();

    try {

      InetAddress inetAddress = InetAddress.getLocalHost();
      hostName = inetAddress.getHostName();

      sb = new StringBuilder();
      sb.append("IP Address=") //
          .append(inetAddress.getHostAddress()) //
          .append(", Host Name=") //
          .append(hostName) //
      ;
      hostId = sb.toString();

    } catch (UnknownHostException e) {

      throw new RuntimeException(e.getMessage());
    }
  }

  protected String addLogStatement(String logStatement) {

    if (allLogStatement == null) {

      allLogStatement = "";
    }

    return allLogStatement +=
        logStatement //
            + System.lineSeparator() //
            + System.lineSeparator(); //
  }

  protected String log() throws LogException {

    commonLog();

    sb = new StringBuilder();
    sb.append("[") //
        .append(filepathClassMethodLineNumber) //
        .append("] [") //
        .append(hostId) //
        .append("] [") //
        .append(systemDateTimeStamp) //
        .append("]") //
    ;
    logStatement = sb.toString();

    logger.log(Level.INFO, logStatement);

    return addLogStatement(logStatement);
  }

  protected void logOnly() throws LogException {

    commonLog();

    sb = new StringBuilder();
    sb.append("[") //
        .append(filepathClassMethodLineNumber) //
        .append("] [") //
        .append(hostId) //
        .append("] [") //
        .append(systemDateTimeStamp) //
        .append("]") //
    ;
    logStatement = sb.toString();

    logger.log(Level.INFO, logStatement);
  }

  protected String logBack() throws LogException {

    commonLog();

    sb = new StringBuilder();
    sb.append("[") //
        .append(filepathClassMethodLineNumber) //
        .append("] [") //
        .append(hostId) //
        .append("] [") //
        .append(systemDateTimeStamp) //
        .append("]") //
    ;
    logStatement = sb.toString();

    return addLogStatement(logStatement);
  }

  protected String log(String message) throws LogException {

    commonLog();

    sb = new StringBuilder();
    sb.append("[") //
        .append(message) //
        .append("] [") //
        .append(filepathClassMethodLineNumber) //
        .append("] [") //
        .append(hostId) //
        .append("] [") //
        .append(systemDateTimeStamp) //
        .append("]") //
    ;
    logStatement = sb.toString();

    logger.log(Level.INFO, logStatement);

    return addLogStatement(logStatement);
  }

  protected void logOnly(String message) throws LogException {

    commonLog();

    sb = new StringBuilder();
    sb.append("[") //
        .append(message) //
        .append("] [") //
        .append(filepathClassMethodLineNumber) //
        .append("] [") //
        .append(hostId) //
        .append("] [") //
        .append(systemDateTimeStamp) //
        .append("]") //
    ;
    logStatement = sb.toString();

    logger.log(Level.INFO, logStatement);
  }

  protected String logBack(String message) throws LogException {

    commonLog();

    sb = new StringBuilder();
    sb.append("[") //
        .append(message) //
        .append("] [") //
        .append(filepathClassMethodLineNumber) //
        .append("] [") //
        .append(hostId) //
        .append("] [") //
        .append(systemDateTimeStamp) //
        .append("]") //
    ;
    logStatement = sb.toString();

    return addLogStatement(logStatement);
  }

  protected String log(Exception exception) throws LogException {

    commonLog();

    sw = new StringWriter();
    exception.printStackTrace(new PrintWriter(sw));

    sb = new StringBuilder();
    sb.append("[") //
        .append(sw.toString().replaceAll("[\r\n]+", " ").replaceAll("\\s+", " ")) //
        .append("] [") //
        .append(filepathClassMethodLineNumber) //
        .append("] [") //
        .append(hostId) //
        .append("] [") //
        .append(systemDateTimeStamp) //
        .append("]") //
    ;
    logStatement = sb.toString();

    logger.log(Level.SEVERE, logStatement);

    return addLogStatement(logStatement);
  }

  protected void logOnly(Exception exception) throws LogException {

    commonLog();

    sw = new StringWriter();
    exception.printStackTrace(new PrintWriter(sw));

    sb = new StringBuilder();
    sb.append("[") //
        .append(sw.toString().replaceAll("[\r\n]+", " ").replaceAll("\\s+", " ")) //
        .append("] [") //
        .append(filepathClassMethodLineNumber) //
        .append("] [") //
        .append(hostId) //
        .append("] [") //
        .append(systemDateTimeStamp) //
        .append("]") //
    ;
    logStatement = sb.toString();

    logger.log(Level.SEVERE, logStatement);
  }

  protected String logBack(Exception exception) throws LogException {

    commonLog();

    sw = new StringWriter();
    exception.printStackTrace(new PrintWriter(sw));

    sb = new StringBuilder();
    sb.append("[") //
        .append(sw.toString().replaceAll("[\r\n]+", " ").replaceAll("\\s+", " ")) //
        .append("] [") //
        .append(filepathClassMethodLineNumber) //
        .append("] [") //
        .append(hostId) //
        .append("] [") //
        .append(systemDateTimeStamp) //
        .append("]") //
    ;
    logStatement = sb.toString();

    return addLogStatement(logStatement);
  }

  protected String log(Exception exception, String message) throws LogException {

    commonLog();

    sw = new StringWriter();
    exception.printStackTrace(new PrintWriter(sw));

    sb = new StringBuilder();
    sb.append("[") //
        .append(sw.toString().replaceAll("[\r\n]+", " ").replaceAll("\\s+", " ")) //
        .append("] [") //
        .append(message) //
        .append("] [") //
        .append(filepathClassMethodLineNumber) //
        .append("] [") //
        .append(hostId) //
        .append("] [") //
        .append(systemDateTimeStamp) //
        .append("]") //
    ;
    logStatement = sb.toString();

    logger.log(Level.SEVERE, logStatement);

    return addLogStatement(logStatement);
  }

  protected void logOnly(Exception exception, String message) throws LogException {

    commonLog();

    sw = new StringWriter();
    exception.printStackTrace(new PrintWriter(sw));

    sb = new StringBuilder();
    sb.append("[") //
        .append(sw.toString().replaceAll("[\r\n]+", " ").replaceAll("\\s+", " ")) //
        .append("] [") //
        .append(message) //
        .append("] [") //
        .append(filepathClassMethodLineNumber) //
        .append("] [") //
        .append(hostId) //
        .append("] [") //
        .append(systemDateTimeStamp) //
        .append("]") //
    ;
    logStatement = sb.toString();

    logger.log(Level.SEVERE, logStatement);
  }

  protected String logBack(Exception exception, String message) throws LogException {

    commonLog();

    sw = new StringWriter();
    exception.printStackTrace(new PrintWriter(sw));

    sb = new StringBuilder();
    sb.append("[") //
        .append(sw.toString().replaceAll("[\r\n]+", " ").replaceAll("\\s+", " ")) //
        .append("] [") //
        .append(message) //
        .append("] [") //
        .append(filepathClassMethodLineNumber) //
        .append("] [") //
        .append(hostId) //
        .append("] [") //
        .append(systemDateTimeStamp) //
        .append("]") //
    ;
    logStatement = sb.toString();

    return addLogStatement(logStatement);
  }

  protected StackTraceElement getStackTraceElement() {

    boolean found = false;

    for (StackTraceElement eachSte : Thread.currentThread().getStackTrace()) {

      if (eachSte.getClassName().contains(TeresaLogger.class.getName())) {

        found = true;

      } else if (found && !eachSte.getClassName().contains(TeresaLogger.class.getName())) {

        ste = eachSte;
        break;
      }
    }

    return ste;
  }

  protected String logJoined(List<String> inputs) {

    StringBuilder sb = new StringBuilder();

    for (int index = 0; index < inputs.size(); index++) {

      sb.append(inputs.get(index));

      if (index != inputs.size() - 1) {

        sb.append(",");
      }
    }

    return sb.toString();
  }

  protected List<String> splitLog(String log) {

    String localLog = (log == null || log.trim().isEmpty()) ? "" : log.trim();

    List<String> inputsList = new LinkedList<String>();

    // Split the input by "," to separate the inputs
    String[] parts = localLog.trim().split(",");

    // Add each part into the list
    for (String part : parts) {

      if (!part.trim().isEmpty()) {

        inputsList.add(part);
      }
    }

    return inputsList;
  }

  abstract String logNew() throws LogException;

  abstract String logNewBack() throws LogException;

  abstract String logContinue() throws LogException;

  abstract String logContinueBack() throws LogException;

  abstract String logNew(String message) throws LogException;

  abstract String logNewBack(String message) throws LogException;

  abstract String logContinue(String message) throws LogException;

  abstract String logContinueBack(String message) throws LogException;

  abstract String logNew(Exception exception) throws LogException;

  abstract String logNewBack(Exception exception) throws LogException;

  abstract String logContinue(Exception exception) throws LogException;

  abstract String logContinueBack(Exception exception) throws LogException;

  abstract String logNew(Exception exception, String message) throws LogException;

  abstract String logNewBack(Exception exception, String message) throws LogException;

  abstract String logContinue(Exception exception, String message) throws LogException;

  abstract String logContinueBack(Exception exception, String message) throws LogException;

  abstract String logHostTimeBack() throws LogException;
}

package com.ddlg.webapp.infra;

import java.io.*;
import org.apache.log4j.*;

import com.opensymphony.xwork2.ActionSupport;

@SuppressWarnings("serial")
public class ActionSuper extends ActionSupport {
    /** Logger. */
    //protected final Logger log = Logger.getLogger(getClass());
    
	protected final Logger log = Logger.getLogger(getClass());
    
	 private static Logger sysOutLogger = Logger.getLogger("SYSOUT");
	    private static Logger sysErrLogger = Logger.getLogger("SYSERR");

	    public static final PrintStream sysout = System.out;
	    public static final PrintStream syserr = System.err;

	    public static void bindSystemStreams() {
	        // Enable autoflushs
	        System.setOut(new PrintStream(new LoggingOutputStream(sysOutLogger, Level.INFO), true));
	        System.setErr(new PrintStream(new LoggingOutputStream(sysErrLogger, Level.ERROR), true));
	    }

	    public static void unbindSystemStreams() {
	        System.setOut(sysout);
	        System.setErr(syserr);
	    }
	
	
	
//    public void tieSystemOutAndErrToLog() {
//        System.setOut(createLoggingProxy(System.out));
//        System.setErr(createLoggingProxy(System.err));
//    }
//
//    public PrintStream createLoggingProxy(final PrintStream realPrintStream) {
//        return new PrintStream(realPrintStream) {
//            public void print(final String string) {
//                //realPrintStream.print(string);
//                log.info(string);
//            }
//        };
//    }
}
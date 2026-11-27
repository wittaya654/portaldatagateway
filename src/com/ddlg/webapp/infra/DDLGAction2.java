package com.ddlg.webapp.infra;

import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.apache.struts2.ServletActionContext;
import org.apache.struts2.interceptor.SessionAware;

import com.bg.common.Env;
import com.opensymphony.xwork2.ActionContext;
import com.opensymphony.xwork2.Preparable;

@SuppressWarnings("serial")
public abstract class DDLGAction2 extends DDLGAction implements Preparable, SessionAware {

	private String command; // execute method
	public InputStream inputStream;
	public String mode;
	
	/* page (incase ajax call: not all prop use) */
	public int totalRecord = 0;
	public int shownRecord = 0;
	public int shownPage = 0; // currentPage, also indicate page to search
	public int totalPage = 0;

	protected Map<String, Object> ss; // alias of getSession
	protected HttpServletRequest rq; // alias of getRequest

	public String l_depName;
	public String l_depCode;
	public String l_userName;

	protected abstract String _execute() throws Exception ; // default method if command is null
	
	public String execute() throws Exception {
		
		
		startStopWatch();
		String result = null;
		try {
			//log.debug("------------------------------------------------------------------------------------");
			//log.debug(this.getClass().getSimpleName()+", command=" + command + ", mode=" + mode +" ["+l_userName+":"+l_depCode+"]");
			//log.debug("------------------------------------------------------------------------------------");
			if (command == null) {
				result =_execute();
			}else{
				result = invokeActionMethod();
			}
		} catch (InvocationTargetException e) {
			Exception ex = (Exception) e.getCause();
			ex.printStackTrace();
			throw ex;
		}catch (Exception e) {
			e.printStackTrace();
			throw e;
		}finally{
			
		}

		return returnFromAction(this.getClass().getName(), result) ;
	}

	

	private String invokeActionMethod() throws IllegalArgumentException, IllegalAccessException, InvocationTargetException, SecurityException, NoSuchMethodException {
		Method actionMethod;
		actionMethod = this.getClass().getMethod(this.command);
		return (String) actionMethod.invoke(this);
	}


	public void setSession(Map<String, Object> session) {
		this.ss = session;
	}
	/*----------------------------------------------------------------------------------------------
	 * Combobox
	 ----------------------------------------------------------------------------------------------*/

	public String getParameterMapStr(Map m) {
		String r = "";
		LinkedHashSet s = new LinkedHashSet(m.keySet());
		Iterator it = s.iterator();
		for (int i = 0; it.hasNext(); i++) {
			String k = (String) it.next();
			Object[] val = (Object[]) m.get(k);
			r += (k + "=" + val[0]) ;
			if(it.hasNext()){
				r+=", ";
			}
		}
		return r;
	}



	public boolean continueCheck(Map r) {
		boolean isContinueAll = false; // true =alway continue

		Iterator it = r.keySet().iterator();
		for (int i = 0; it.hasNext(); i++) {
			String k = (String) it.next();
			if ("status".equals(k)) {
				String v = (String) r.get(k);
				if ("Fail".equals(v) || "Reject".equals(v) || "Warn".equals(v)) {
					return isContinueAll;
				}
			}
		}

		return true;
	}

	public boolean isPassAll(Map r) {
		boolean ok = true;
		Iterator it = r.keySet().iterator();
		for (int i = 0; it.hasNext(); i++) {
			String k = (String) it.next();
			if ("status".equals(k)) {
				String v = (String) r.get(k);
				if ("Fail".equals(v) || "Reject".equals(v) || "Warn".equals(v)) {
					return false;
				}
			}
		}

		return ok;
	}

	public String getProperty(String key) throws IOException{
		return Env.get(key);
	}
	
	/*-----------------------------------------------
	 * Auto gen Section
	 -----------------------------------------------*/

	public InputStream getInputStream() {
		return inputStream;
	}

	public void setInputStream(InputStream inputStream) {
		this.inputStream = inputStream;
	}

	public String getMode() {
		return mode;
	}

	public void setMode(String mode) {
		this.mode = mode;
	}

	public Map<String, Object> getSs() {
		return ss;
	}

	public void setSs(Map<String, Object> ss) {
		this.ss = ss;
	}

	public HttpServletRequest getRq() {
		return rq;
	}

	public void setRq(HttpServletRequest rq) {
		this.rq = rq;
	}

	public String getL_depName() {
		return l_depName;
	}

	public void setL_depName(String l_depName) {
		this.l_depName = l_depName;
	}

	public String getL_depCode() {
		return l_depCode;
	}

	public void setL_depCode(String l_depCode) {
		this.l_depCode = l_depCode;
	}

	public String getL_userName() {
		return l_userName;
	}

	public void setL_userName(String l_userName) {
		this.l_userName = l_userName;
	}

	public String getCommand() {
		return command;
	}

	public void setCommand(String command) {
		this.command = command;
	}

	public int getTotalRecord() {
		return totalRecord;
	}

	public void setTotalRecord(int totalRecord) {
		this.totalRecord = totalRecord;
	}

	public int getShownRecord() {
		return shownRecord;
	}

	public void setShownRecord(int shownRecord) {
		this.shownRecord = shownRecord;
	}

	public int getShownPage() {
		return shownPage;
	}

	public void setShownPage(int shownPage) {
		this.shownPage = shownPage;
	}

	public int getTotalPage() {
		return totalPage;
	}

	public void setTotalPage(int totalPage) {
		this.totalPage = totalPage;
	}

}

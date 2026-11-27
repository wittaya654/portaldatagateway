package ddlg.util;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.apache.struts2.ServletActionContext;

public class HttpUtils {
	
	public static String getBodyString() throws Exception {
		HttpServletRequest request = ServletActionContext.getRequest();
		return getBodyString(request);
	}
	
	public static Map<String, String> getHeadersInfo() {
		HttpServletRequest request = ServletActionContext.getRequest();
		return getHeadersInfo(request);
	}
	
	public static HttpServletRequest getRequstObject() {
		HttpServletRequest request = ServletActionContext.getRequest();
		return request;
	}
	
	public static String getBodyString(HttpServletRequest request) throws Exception {
		String body = null;
	    StringBuilder stringBuilder = new StringBuilder();
	    BufferedReader bufferedReader = null;
	    	    
		try {
	        InputStream jsonStream = request.getInputStream();
	        if (jsonStream != null) {
	            bufferedReader = new BufferedReader(new InputStreamReader(jsonStream, "UTF-8"));
	            char[] charBuffer = new char[128];
	            int bytesRead = -1;
	            while ((bytesRead = bufferedReader.read(charBuffer)) > 0) {
	                stringBuilder.append(charBuffer, 0, bytesRead);
	            }
	        } else {
	            stringBuilder.append("");
	        }
	    } catch (IOException ex) {
	        throw ex;
	    } finally {
	        if (bufferedReader != null) {
	            try {
	                bufferedReader.close();
	            } catch (IOException ex) {
	                throw ex;
	            }
	        }
	    }

	    body = stringBuilder.toString();
	    
	    return body;
	}
	
	public static Map<String, String> getHeadersInfo(HttpServletRequest request) {

        Map<String, String> map = new HashMap<String, String>();

        Enumeration<String> headerNames = request.getHeaderNames();
        while (headerNames.hasMoreElements()) {
            String key = (String) headerNames.nextElement();
            String value = request.getHeader(key);
            map.put(key, value);
        }

        return map;
    }
}

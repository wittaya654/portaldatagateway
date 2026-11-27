package ddlg.util;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.PropertyResourceBundle;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.log4j.Logger;

import ddlg.api.rest.RESTAPI;

public class AddReadServlet extends javax.servlet.http.HttpServlet implements javax.servlet.Servlet {

	/**
	 * 
	 */
	private static final long serialVersionUID = 454485035008889270L;

	public static PropertyResourceBundle messageResource = null;
	
	Logger log = Logger.getLogger(AddReadServlet.class);
	
	public void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {
		PrintWriter out = res.getWriter();
    	
        handleRequest(req, res, out);
    }
 
    public void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException {
    	PrintWriter out = res.getWriter();
    	
        handleRequest(req, res, out);
    }
 
    public void handleRequest(HttpServletRequest req, HttpServletResponse res, PrintWriter out) throws IOException 
    {
    	try {
	        res.setContentType("text/plain");
	        String type = req.getParameter("type");
	        String name = req.getParameter("name");
	        String userUuId = req.getParameter("userUuId");
	        String role = req.getParameter("role");
	        String faculty = req.getParameter("faculty");
	        String redirectUrl = req.getParameter("redirectUrl");
	        
	        System.out.println("type = "+type);
    		System.out.println("name = "+name);
    		System.out.println("userUuId = "+userUuId);
    		System.out.println("role = "+role);
    		System.out.println("faculty = "+faculty);
    		System.out.println("redirectUrl = "+redirectUrl);
	        
    		out.println("type : "+type);
    		out.println("name : "+name);
    		out.println("userUuId : "+userUuId);
    		out.println("role : "+role);
    		out.println("faculty : "+faculty);
    		out.println("redirectUrl : "+redirectUrl);
    		
	        RESTAPI restAPI = new RESTAPI();
			try {
//				restAPI.insertData(userUuId, redirectUrl, type, name, role, faculty);
			} catch (Exception e) {
				e.printStackTrace();
			} 
			
			//v1
			//res.setStatus(HttpServletResponse.SC_FOUND);//302
		    //res.setHeader("Location", BIH_URL+pageURL);
			
			//v2
			req.setAttribute("Request-Attribute", "Value of Attribute ");
			res.sendRedirect(redirectUrl);
			
			log.debug("res.sendRedirect = "+redirectUrl);
			
		} catch ( Exception e) {
			e.printStackTrace();
		}
    }

}
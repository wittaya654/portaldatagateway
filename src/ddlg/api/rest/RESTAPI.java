package ddlg.api.rest;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.text.DateFormat;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import javax.ws.rs.Consumes;
import javax.ws.rs.GET;//jersey-bundle-1.19.4.jar
import javax.ws.rs.POST;
import javax.ws.rs.Path;//jersey-bundle-1.19.4.jar
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;//jersey-bundle-1.19.4.jar
import javax.ws.rs.QueryParam;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import javax.ws.rs.core.Response.ResponseBuilder;

import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.log4j.Logger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import com.bg.common.Meter;
import com.ddlg.webapp.infra.Configuration;

@Path("/v1")
public class RESTAPI {
	
	protected final Logger log = Logger.getLogger(RESTAPI.class);
	
	private String fileName;
	private String dirName;
	private Boolean isMockupFileName = false;
	private Boolean isCallback = true;
	private static String CLIENT_ID = "alice_ro";
	private static String CLIENT_SECRET = "Alicero2026!";
	
	/*-----------------------------------------------------------
	 *  getVersion
	 -----------------------------------------------------------*/
	@Path("/getVersion")
	@GET
	@Consumes({MediaType.APPLICATION_JSON})
    @Produces({MediaType.APPLICATION_JSON})
	public Response getVersion() throws JSONException 
	{
		/**context root : oiedatagateway
		 * url-pattern : marketplace //web.xml
		 * url : http://localhost:8080/oiedatagateway/marketplace/v1/getVersion
		 */	
		
		String status = Configuration.getInstance().getVersion("app.api.version.status", "1.0.0");
		String update = Configuration.getInstance().getVersion("app.api.version.update", "2026-07-22");
		String clientName = Configuration.getInstance().getVersion("app.client.name", "DataServicePortal");
		
		JSONObject jsonObject = new JSONObject();

		jsonObject.put("name", clientName);
		jsonObject.put("version", status);
		jsonObject.put("update", update);
		
		String result = jsonObject.toString();
		return Response.status(200).entity(result).build();
	}
	
	/*-----------------------------------------------------------
	 *  dcio_checklist
	 -----------------------------------------------------------*/
	@Path("/dcio_checklist")
	@GET
	@Consumes({MediaType.APPLICATION_JSON})
    @Produces({MediaType.APPLICATION_JSON})
	public Response dcio_checklist() throws JSONException 
	{
		/**context root : poc_gateway_25m3
		 * url-pattern : api //web.xm
		 * url : http://localhost:8080/poc_gateway_25m3/marketplace/v1/dcio_checklist
		 */	
		
		String resultString = mockupJsonString();
		JSONObject jsonObject = new JSONObject(resultString);
		String result = jsonObject.toString();
		return Response.status(200).entity(result).build();
	}
	
	/*-----------------------------------------------------------
	 *  Mock-up OIE-Oauth
	 -----------------------------------------------------------*/
    @Path("/Mock-up/OIE-Oauth/")
	@GET
	@Consumes({MediaType.APPLICATION_JSON})
    @Produces({MediaType.APPLICATION_JSON})
    public Response OIE_Oauth(
    	
    ) {
    	/**context root : oiedatagateway
		* url-pattern : v1 //web.xml
		* url : http://localhost:8080/oiedatagateway/marketplace/v1/Mock-up/OIE-Oauth/
		* param : ?year=&tsic=&description=
		*/	
    	JSONObject jsonObject = new JSONObject();
    	try {
    		System.out.println("\n================================================");
    		System.out.println("Call Service Mock-up/OIE-Oauth");
    		System.out.println("================================================\n");
    		
    		System.out.println("Hello /Mock-up/OIE-Oauth/");
    		
    		String res = "{\r\n"
    				+ "    \"token_type\": \"Bearer\",\r\n"
    				+ "    \"expire_in\": 3600,\r\n"
    				+ "    \"refresh_token\": \"15349d5b64f3248947750daff583c42fe3c83a3e2c24830e5a987e0cd3859bc8b708aebbda30e95edac710c4237c5c47\",\r\n"
    				+ "    \"access_token\": \"eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJnaXZlbl9uYW1lIjoi4Lin4Li04LiX4Lii4LiyIiwiZmFtaWx5X25hbWUiOiLguK3guKHguKPguKPguLHguJXguJnguLLguKLguLjguJfguJjguYwiLCJ1bmlxdWVfbmFtZSI6IjQxNjk5MDAwMDE4MTAiLCJlbWFpbCI6Ii0iLCJUZWwiOiItIiwibmJmIjoxNzIzMDAwODQwLCJleHAiOjE3MjMwMDQ0NDAsImlzcyI6Ik9JRSIsImF1ZCI6IkNsaWVudCJ9.duP8phNr3R-6FEBbPd3blj7PD0Ui7rRRJEcGlBWEVYY\",\r\n"
    				+ "    \"scope\": \"openid pid fname lname tel email\",\r\n"
    				+ "    \"id_token\": \"eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJhdF9oYXNoIjoiNDZkZDAyY2JkZDRlYzY2ZmJmYzgxNjI4ZWJhZDFhODg3YjA0ZWE4M2JiNzE1MjUxYWM5ZjcyZDYyYjI5YTViOSIsImF1ZCI6WyIzM2NlNjFlYi0xYjZlLTQ3NmQtYjhjNC03OGQzZWE0NWUzNjMiLCJDbGllbnQiXSwiZXhwIjoxNzIzMDA0NDQwLCJpYXQiOiIxNzIzMDAwNDQ3IiwiaXNzIjoiT0lFIiwiY2hfbG9nIjoidGhhaWQiLCJpc19vZmZpY2VyIjoiRmFsc2UiLCJpc19qdXJpc3RpYyI6IlRydWUiLCJJZGVudGl0eUlkIjoiVGtSRk1rOVVhM2ROUkVGM1RWUm5lRTFCUFQwPSIsIkZuYW1lIjoiTkV4cGJqUk1hVEEwVEdsWU5FeHBhVFJNYVhsSlQwTTBjbVZETkc5bFF6UnZLME0wYnl0RE5ITmxRelJzWlVNMGJXVkROSE4xUXpSdmRVTTBkVTlETkd3clF6UnRUME0xYWtFOVBRPT0iLCJMbmFtZSI6IiIsIlRlbCI6IiIsIkVtYWlsIjoiIiwibmJmIjoxNzIzMDAwODQwfQ.LdJnr_YcOMqmrSqwAnfbkLdH-ri25RuiT3iAkARybVc\"\r\n"
    				+ "}";
    		
    		

    		jsonObject = new JSONObject(res);
    		
    		
    		
    		
    	} catch (Exception e1) {
			e1.printStackTrace();
			//return Response.status(500).build();
		} finally {
			//
		}
    	String result = jsonObject.toString();
    	return Response.status(200).entity(result).build();
	}
	
	/*-----------------------------------------------------------
	 *  downloadCSV
	 -----------------------------------------------------------*/
    @Path("/{collection}/csv/{fieldPairs}/")
	//@POST
	@GET
	@Produces(MediaType.APPLICATION_OCTET_STREAM)
    public Response downloadCSV(
    	@PathParam("collection") String collection
//    	, @QueryParam("year") String year
//    	, @QueryParam("tsic") String tsic
//    	, @QueryParam("description") String description
    	, @PathParam("fieldPairs") String fieldPairs
		, @QueryParam("deliveryId") String deliveryId
		, @QueryParam("datasetId") String datasetId
		, @QueryParam("userId") String userId
//		, @QueryParam("pageSize") Integer pageSize
//		, @QueryParam("shownPage") Integer shownPage
		, @QueryParam("userName") String userName
		, @QueryParam("callbackUrl") String callbackUrl
		, @QueryParam("act") String act
    ) {
    	/**context root : oiedatagateway
		* url-pattern : v1 //web.xml
		* url : http://localhost:8080/oiedatagateway/marketplace/v1/{collection}/csv/a=1&b=2&c=3
		* param : ?year=&tsic=&description=
		*/	
    	
    	try {
    		System.out.println("\n================================================");
    		System.out.println("Call Service /{collection}/csv/{fieldPairs}");
    		System.out.println("================================================\n");
    		
    		System.out.println("collection = "+collection);
//    		System.out.println("year = "+year);
//    		System.out.println("tsic = "+tsic);
//    		System.out.println("description = "+description);
    		System.out.println("deliveryId = "+deliveryId);
    		System.out.println("datasetId = "+datasetId);
    		System.out.println("fieldPairs = "+fieldPairs);
    		System.out.println("userId = "+userId);
    		System.out.println("userName = "+userName);
//    		System.out.println("pageSize = "+pageSize);
//    		System.out.println("shownPage = "+shownPage);
    		System.out.println("callbackUrl = "+callbackUrl);
    		System.out.println("act = "+act);
    		
    		String datasetIdStr = "";
    		if(datasetId != null) {
    			datasetIdStr = "datasetId="+datasetId;
			}
    		
    		System.out.println("\n");
    		System.out.println(" >> Start checkDeliveryOperatingStatus_api");
    		// [2025-06-20] : add checkDeliveryOperatingStatus_api
    		Boolean checkDeliveryOperatingStatus = false;
    		String host = Configuration.getInstance().getValue("app.cbi.marketplace.url", "http://localhost:8080/dd_cubika-ai");
    		String url = host+"/checkDeliveryOperatingStatus_api.action"
    				+"?id="+deliveryId;
    		System.out.println(" >> url_checkDeliveryOperatingStatus_api : "+url);
    		System.out.println("\n");
    		
    		SendAPI sendAPI = new SendAPI();
    		List<String> headers_list = new ArrayList<String>();
    		
    		CloseableHttpClient httpClient = HttpClients.createDefault();
    		CloseableHttpResponse httpResponse = sendAPI.call_get(url, headers_list, httpClient);
    		
    		BufferedReader reader = new BufferedReader(new InputStreamReader(httpResponse.getEntity().getContent(), "UTF-8"));
			
			String inputLine;
			StringBuffer stringBuffer = new StringBuffer();
			while((inputLine = reader.readLine()) != null) {
				stringBuffer.append(inputLine);
			}
			reader.close();
			
			// print result
			//System.out.println(stringBuffer.toString());
			JSONObject json = new JSONObject(stringBuffer.toString());
    		System.out.println(json);
    		
    		JSONArray results = json.getJSONArray("results");
    		if (results != null && results.length() > 0) {
				for (int i = 0; i < results.length(); i++) {
					JSONObject jsonObject = results.getJSONObject(i);
					String json_deliveryId = jsonObject.getString("deliveryId");
					if(deliveryId.equalsIgnoreCase(json_deliveryId)) {
						String status = jsonObject.getString("status");
						if("open".equalsIgnoreCase(status)) {
							checkDeliveryOperatingStatus = true;
							break;
						}
					}
				}
    		}
			if(!checkDeliveryOperatingStatus) {
    			Response response = Response.status(200)
    					.entity("Outside of service hours.")
    					.type("text/plain")
    					.build();
    			return response;
    		}
			
			System.out.println("\n");
    		System.out.println(" >> Start check saveActivityLog_api");
			// Callback saveActivityLog
			if(callbackUrl != null && !"".equalsIgnoreCase(callbackUrl)) {
				if(userName == null || "".equalsIgnoreCase(userName)) {
					userName = "demo01";
				}
	    		//String host_activityLog = Configuration.getInstance().getValue("app.portal.marketplace.url", "http://localhost:8080/dd_cubika-ai");
				String safeDecoded = URLDecoder.decode(callbackUrl.replace("+", "%2B"));
				String host_activityLog = safeDecoded;
				String url_activityLog = host_activityLog+"/saveActivityLog_api.action"
	    				+"?action=Download"
	    				+"&deliveryId="+deliveryId
	    				+"&datasetId="+datasetId
	    				+"&cookieUUID="+userId
	    				+"&userName="+userName
	    				+"&format=CSV"
	    				;
				System.out.println(" >> url_saveActivityLog_api : "+url_activityLog);
				System.out.println("\n");
				try (CloseableHttpClient httpClient_activityLog = HttpClients.createDefault()) {
					CloseableHttpResponse httpResponse_activityLog = sendAPI.call_get(url_activityLog, headers_list, httpClient_activityLog);
					//httpResponse_activityLog.close();
				}
			}
			
			System.out.println("\n");
//    		System.out.println(" >> Start downloadCSV_stream");
			// download file
//    		host = Configuration.getInstance().getValue("app.cbi.marketplace.url", "http://localhost:8080/dd_cubika-ai");
////    		url = host+"/marketplace/v1/downloadCSV.action"
//    		url = host+"/marketplace/v1/downloadCSV_stream.action"
//    				+"?collection="+java.net.URLEncoder.encode(collection, "UTF-8").replace("+", "%20")
////    	    		+"&year="+year
////    	    		+"&tsic="+tsic
////    	    		+"&description="+java.net.URLEncoder.encode(description, "UTF-8").replace("+", "%20");
//    				+"&deliveryId="+deliveryId
//    				+"&"+datasetIdStr
//    				+"&"+fieldPairs
//    				+"&userId="+userId
////    				+"&pageSize="+pageSize
////    				+"&shownPage="+shownPage
//    		;
//    		System.out.println(" >> url_downloadCSV_stream : "+url);
			
			System.out.println(" >> Start /delivery/v1/data_stream.action");
    		url = host+"/delivery/v1/data_stream.action"
    				+"?deliveryId="+deliveryId
    				+"&"+datasetIdStr
    				;
    		System.out.println(" >> url /delivery/v1/data_stream.action : "+url);
    		System.out.println("\n");
    		
    		sendAPI = new SendAPI();
    		headers_list = new ArrayList<String>();
    		
//    		String client_id = CLIENT_ID;
//    		String client_secret = CLIENT_SECRET;
//    		String str = client_id+":"+client_secret;
//			String authorization = "Basic " + new String(Base64.getEncoder().encode(str.getBytes()));
//    		headers_list.add("Authorization:"+authorization);
    		
    		String access_token = act;
    		String authorization = "Bearer " + access_token;
        	headers_list.add("Authorization:"+authorization);
    		
    		if(isMockupFileName) {
    			fileName = "province_th-test.csv";
    		}
    		else {
    			httpClient = HttpClients.createDefault();
        		httpResponse = sendAPI.call_get(url, headers_list, httpClient);
        	
        		for(Header header : httpResponse.getAllHeaders()) {
    				if("Content-Disposition".equalsIgnoreCase(header.getName())) {
    					fileName = header.getValue();
    					fileName = fileName.replace("attachment;filename=\"", "").replace("\"", "");
    				}
    			}
    		}
    		
    		String fs = System.getProperty("file.separator");
			dirName = Configuration.getInstance().getValue("vault.media.tmp.path", "");
			if(!"/".equals(dirName.substring(dirName.length()-1, dirName.length()) )){
				dirName += fs;
			}
			
			//return download(dirName, fileName);
			return convertToJaxRsResponse(httpResponse);
			
    	} catch (Exception e1) {
			e1.printStackTrace();
			return Response.status(500).build();
		} finally {
			//
		}
    	//return download(dirName, fileName);
    	
	}
    
    /*-----------------------------------------------------------
     *  downloadExcel
	 -----------------------------------------------------------*/
    @Path("/{collection}/excel/{fieldPairs}/")
    //@POST
    @GET
    @Produces(MediaType.APPLICATION_OCTET_STREAM)
    public Response downloadExcel(
    		@PathParam("collection") String collection
    		, @PathParam("fieldPairs") String fieldPairs
    		, @QueryParam("deliveryId") String deliveryId
    		, @QueryParam("datasetId") String datasetId
    		, @QueryParam("userId") String userId
    		, @QueryParam("userName") String userName
    		, @QueryParam("callbackUrl") String callbackUrl
    		) {
    	/**context root : oiedatagateway
    	 * url-pattern : v1 //web.xml
    	 * url : http://localhost:8080/oiedatagateway/marketplace/v1/{collection}/excel/a=1&b=2&c=3
    	 * param : ?year=&tsic=&description=
    	 */	
    	
    	try {
    		System.out.println("\n================================================");
    		System.out.println("Call Service /{collection}/excel/{fieldPairs}");
    		System.out.println("================================================\n");
    		
    		System.out.println("collection = "+collection);
    		System.out.println("deliveryId = "+deliveryId);
    		System.out.println("datasetId = "+datasetId);
    		System.out.println("fieldPairs = "+fieldPairs);
    		System.out.println("userId = "+userId);
    		System.out.println("userName = "+userName);
    		System.out.println("callbackUrl = "+callbackUrl);
    		
    		String datasetIdStr = "";
    		if(datasetId != null) {
    			datasetIdStr = "datasetId="+datasetId;
    		}
    		
    		System.out.println("\n");
    		System.out.println(" >> Start checkDeliveryOperatingStatus_api");
    		// [2025-06-20] : add checkDeliveryOperatingStatus_api
    		Boolean checkDeliveryOperatingStatus = false;
    		String host = Configuration.getInstance().getValue("app.cbi.marketplace.url", "http://localhost:8080/dd_cubika-ai");
    		String url = host+"/checkDeliveryOperatingStatus_api.action"
    				+"?id="+deliveryId;
    		System.out.println(" >> url_checkDeliveryOperatingStatus_api : "+url);
    		System.out.println("\n");
    		
    		SendAPI sendAPI = new SendAPI();
    		List<String> headers_list = new ArrayList<String>();
    		
    		CloseableHttpClient httpClient = HttpClients.createDefault();
    		CloseableHttpResponse httpResponse = sendAPI.call_get(url, headers_list, httpClient);
    		
    		BufferedReader reader = new BufferedReader(new InputStreamReader(httpResponse.getEntity().getContent(), "UTF-8"));
			
			String inputLine;
			StringBuffer stringBuffer = new StringBuffer();
			while((inputLine = reader.readLine()) != null) {
				stringBuffer.append(inputLine);
			}
			reader.close();
			
			// print result
			JSONObject json = new JSONObject(stringBuffer.toString());
    		System.out.println(json);
    		
    		JSONArray results = json.getJSONArray("results");
    		if (results != null && results.length() > 0) {
				for (int i = 0; i < results.length(); i++) {
					JSONObject jsonObject = results.getJSONObject(i);
					String json_deliveryId = jsonObject.getString("deliveryId");
					if(deliveryId.equalsIgnoreCase(json_deliveryId)) {
						String status = jsonObject.getString("status");
						if("open".equalsIgnoreCase(status)) {
							checkDeliveryOperatingStatus = true;
							break;
						}
					}
				}
    		}
			if(!checkDeliveryOperatingStatus) {
    			Response response = Response.status(200)
    					.entity("Outside of service hours.")
    					.type("text/plain")
    					.build();
    			return response;
    		}
    		
			System.out.println("\n");
    		System.out.println(" >> Start check saveActivityLog_api");
			// Callback saveActivityLog
    		if(callbackUrl != null && !"".equalsIgnoreCase(callbackUrl)) {
    			if(userName == null || "".equalsIgnoreCase(userName)) {
    				userName = "demo01";
    			}
        		//String host_activityLog = Configuration.getInstance().getValue("app.portal.marketplace.url", "http://localhost:8080/dd_cubika-ai");
    			String safeDecoded = URLDecoder.decode(callbackUrl.replace("+", "%2B"));
				String host_activityLog = safeDecoded;
    			String url_activityLog = host_activityLog+"/saveActivityLog_api.action"
        				+"?action=Download"
        				+"&deliveryId="+deliveryId
        				+"&datasetId="+datasetId
        				+"&cookieUUID="+userId
        				+"&userName="+userName
        				+"&format=EXCEL"
        				;
    			System.out.println(" >> url_saveActivityLog_api : "+url_activityLog);
				System.out.println("\n");
    			try (CloseableHttpClient httpClient_activityLog = HttpClients.createDefault()) {
    				CloseableHttpResponse httpResponse_activityLog = sendAPI.call_get(url_activityLog, headers_list, httpClient_activityLog);
    				//httpResponse_activityLog.close();
    			}
    		}
			
    		System.out.println("\n");
    		System.out.println(" >> Start downloadExcel_stream");
			// download file
    		host = Configuration.getInstance().getValue("app.cbi.marketplace.url", "http://localhost:8080/dd_cubika-ai");
//    		url = host+"/marketplace/v1/downloadExcel.action"
    		url = host+"/marketplace/v1/downloadExcel_stream.action"
    				+"?collection="+java.net.URLEncoder.encode(collection, "UTF-8").replace("+", "%20")
    				+"&deliveryId="+deliveryId
    				+"&"+datasetIdStr
    				+"&"+fieldPairs
    				+"&userId="+userId
    				;
    		System.out.println(" >> url_downloadExcel_stream : "+url);
    		System.out.println("\n");
    		
    		sendAPI = new SendAPI();
    		headers_list = new ArrayList<String>();
    		
    		if(isMockupFileName) {
    			fileName = "province_th-test.xlsx";
    		}
    		else {
	    		httpClient = HttpClients.createDefault();
	    		httpResponse = sendAPI.call_get(url, headers_list, httpClient);
	    		
	    		for(Header header : httpResponse.getAllHeaders()) {
	    			if("Content-Disposition".equalsIgnoreCase(header.getName())) {
	    				fileName = header.getValue();
	    				fileName = fileName.replace("attachment;filename=\"", "").replace("\"", "");
	    			}
	    		}
    		}
    		
    		String fs = System.getProperty("file.separator");
    		dirName = Configuration.getInstance().getValue("vault.media.tmp.path", "");
    		if(!"/".equals(dirName.substring(dirName.length()-1, dirName.length()) )){
    			dirName += fs;
    		}
    		
    		//return download(dirName, fileName);
			return convertToJaxRsResponse(httpResponse);
			
    	} catch (Exception e1) {
    		e1.printStackTrace();
    		return Response.status(500).build();
    	} finally {
    		//
    	}
    	//return download(dirName, fileName);
    	
    }
    
    /*-----------------------------------------------------------
     *  downloadAPI
	 -----------------------------------------------------------*/
    @Path("/{collection}/data/{fieldPairs}/")
    //@POST
    @GET
//    @Consumes({MediaType.APPLICATION_JSON})
//    @Produces({MediaType.APPLICATION_JSON})
    @Produces(MediaType.APPLICATION_OCTET_STREAM)
    public Response downloadAPI(
    		@PathParam("collection") String collection
//        	, @QueryParam("year") String year
//        	, @QueryParam("tsic") String tsic
//        	, @QueryParam("description") String description
    		, @PathParam("fieldPairs") String fieldPairs
    		, @QueryParam("deliveryId") String deliveryId
    		, @QueryParam("datasetId") String datasetId
    		, @QueryParam("userId") String userId
    		, @QueryParam("userName") String userName
    		, @QueryParam("pageSize") Integer pageSize
    		, @QueryParam("shownPage") Integer shownPage
    		, @QueryParam("callbackUrl") String callbackUrl
    		, @QueryParam("act") String act
    		) {
    	/**context root : oiedatagateway
    	 * url-pattern : marketplace //web.xml
    	 * url : http://localhost:8080/oiedatagateway/marketplace/v1/{collection}/data/a=1&b=2&c=3
    	 * param : ?deliveryId=&datasetId=
    	 */	
    	
    	try {
    		System.out.println("\n================================================");
    		System.out.println("Call Service /{collection}/data/{fieldPairs}");
    		System.out.println("================================================\n");
    		
    		System.out.println("collection = "+collection);
    		System.out.println("deliveryId = "+deliveryId);
    		System.out.println("datasetId = "+datasetId);
    		System.out.println("fieldPairs = "+fieldPairs);
    		System.out.println("userId = "+userId);
    		System.out.println("userName = "+userName);
    		System.out.println("callbackUrl = "+callbackUrl);
    		
    		System.out.println("pageSize = "+pageSize);
    		System.out.println("shownPage = "+shownPage);
    		
    		System.out.println("act = "+act);
    		
    		String datasetIdStr = "";
    		if(datasetId != null) {
    			datasetIdStr = "datasetId="+datasetId;
			}
    		
    		System.out.println("\n");
    		System.out.println(" >> Start checkDeliveryOperatingStatus_api");
    		// [2025-06-20] : add checkDeliveryOperatingStatus_api
    		Boolean checkDeliveryOperatingStatus = false;
    		String host = Configuration.getInstance().getValue("app.cbi.marketplace.url", "http://localhost:8080/dd_cubika-ai");
    		String url = host+"/checkDeliveryOperatingStatus_api.action"
    				+"?id="+deliveryId;
    		System.out.println(" >> url_checkDeliveryOperatingStatus_api : "+url);
    		System.out.println("\n");
    		
    		SendAPI sendAPI = new SendAPI();
    		List<String> headers_list = new ArrayList<String>();
    		
    		CloseableHttpClient httpClient = HttpClients.createDefault();
    		CloseableHttpResponse httpResponse = sendAPI.call_get(url, headers_list, httpClient);
    		
    		BufferedReader reader = new BufferedReader(new InputStreamReader(httpResponse.getEntity().getContent(), "UTF-8"));
			
			String inputLine;
			StringBuffer stringBuffer = new StringBuffer();
			while((inputLine = reader.readLine()) != null) {
				stringBuffer.append(inputLine);
			}
			reader.close();
			
			// print result
			//System.out.println(stringBuffer.toString());
			JSONObject json = new JSONObject(stringBuffer.toString());
    		System.out.println(json);
    		
    		JSONArray results = json.getJSONArray("results");
    		if (results != null && results.length() > 0) {
				for (int i = 0; i < results.length(); i++) {
					JSONObject jsonObject = results.getJSONObject(i);
					String json_deliveryId = jsonObject.getString("deliveryId");
					if(deliveryId.equalsIgnoreCase(json_deliveryId)) {
						String status = jsonObject.getString("status");
						if("open".equalsIgnoreCase(status)) {
							checkDeliveryOperatingStatus = true;
							break;
						}
					}
				}
    		}
			if(!checkDeliveryOperatingStatus) {
    			Response response = Response.status(200)
    					.entity("Outside of service hours.")
    					.type("text/plain")
    					.build();
    			return response;
    		}
    		
			System.out.println("\n");
    		System.out.println(" >> Start check saveActivityLog_api");
			// Callback saveActivityLog
			if(callbackUrl != null && !"".equalsIgnoreCase(callbackUrl)) {
				if(userName == null || "".equalsIgnoreCase(userName)) {
					userName = "demo01";
				}
	    		//String host_activityLog = Configuration.getInstance().getValue("app.portal.marketplace.url", "http://localhost:8080/dd_cubika-ai");
				String safeDecoded = URLDecoder.decode(callbackUrl.replace("+", "%2B"));
				String host_activityLog = safeDecoded;
				String url_activityLog = host_activityLog+"/saveActivityLog_api.action"
	    				+"?action=API"
	    				+"&deliveryId="+deliveryId
	    				+"&datasetId="+datasetId
	    				+"&cookieUUID="+userId
	    				+"&userName="+userName
	    				+"&format=API"
	    				;
				System.out.println(" >> url_saveActivityLog_api : "+url_activityLog);
				System.out.println("\n");
				try (CloseableHttpClient httpClient_activityLog = HttpClients.createDefault()) {
					CloseableHttpResponse httpResponse_activityLog = sendAPI.call_get(url_activityLog, headers_list, httpClient_activityLog);
					//httpResponse_activityLog.close();
				}
			}
						
			System.out.println("\n");
//    		System.out.println(" >> Start downloadAPI_stream");
//			// download file
//    		host = Configuration.getInstance().getValue("app.cbi.marketplace.url", "http://localhost:8080/dd_cubika-ai");
////    		url = host+"/marketplace/v1/downloadAPI.action"
//    		url = host+"/marketplace/v1/downloadAPI_stream.action"
//		    		+"?collection="+java.net.URLEncoder.encode(collection, "UTF-8").replace("+", "%20")
////		    		+"&year="+year
////		    		+"&tsic="+tsic
////		    		+"&description="+java.net.URLEncoder.encode(description, "UTF-8").replace("+", "%20")
//    				+"&deliveryId="+deliveryId
//    				+"&"+datasetIdStr
//    				+"&"+fieldPairs
//    				+"&userId="+userId
//    		;
//    		System.out.println(" >> url_downloadAPI_stream : "+url);
    		
			System.out.println(" >> Start /delivery/v1/data_stream.action");
    		url = host+"/delivery/v1/data_stream.action"
    				+"?deliveryId="+deliveryId
    				+"&"+datasetIdStr
    				;
    		System.out.println(" >> url /delivery/v1/data_stream.action : "+url);
			System.out.println("\n");
    		
    		//version download API (csv)
    		if(isMockupFileName) {
    			fileName = "province_th-test.csv";
    		}
    		else {
	    		sendAPI = new SendAPI();
	    		headers_list = new ArrayList<String>();
	    		
//	    		String client_id = CLIENT_ID;
//	    		String client_secret = CLIENT_SECRET;
//	    		String str = client_id+":"+client_secret;
//				String authorization = "Basic " + new String(Base64.getEncoder().encode(str.getBytes()));
//	    		headers_list.add("Authorization:"+authorization);
	    		
	    		String access_token = act;
	    		String authorization = "Bearer " + access_token;
	        	headers_list.add("Authorization:"+authorization);
	        	
	    		httpClient = HttpClients.createDefault();
	    		httpResponse = sendAPI.call_get(url, headers_list, httpClient);
	    		
	    		for(Header header : httpResponse.getAllHeaders()) {
					if("Content-Disposition".equalsIgnoreCase(header.getName())) {
						fileName = header.getValue();
						fileName = fileName.replace("attachment;filename=\"", "").replace("\"", "");
					}
				}
    		}
    		
    		String fs = System.getProperty("file.separator");
			dirName = Configuration.getInstance().getValue("vault.media.tmp.path", "");
			if(!"/".equals(dirName.substring(dirName.length()-1, dirName.length()) )){
				dirName += fs;
			}
			
    		//return download(dirName, fileName);
			return convertToJaxRsResponse(httpResponse);
			
    	} catch (Exception e1) {
    		e1.printStackTrace();
    		return Response.status(500).build();
    	}
    }
    
    /*-----------------------------------------------------------
     *  apijson
	 -----------------------------------------------------------*/
    @Path("/{collection}/apijson/{fieldPairs}/")
    //@POST
    @GET
    @Consumes({MediaType.APPLICATION_JSON})
    @Produces({MediaType.APPLICATION_JSON})
//    @Produces(MediaType.APPLICATION_OCTET_STREAM)
    public Response apiJSON(
    		@PathParam("collection") String collection
//        	, @QueryParam("year") String year
//        	, @QueryParam("tsic") String tsic
//        	, @QueryParam("description") String description
    		, @PathParam("fieldPairs") String fieldPairs
    		, @QueryParam("deliveryId") String deliveryId
    		, @QueryParam("datasetId") String datasetId
    		, @QueryParam("userId") String userId
    		, @QueryParam("userName") String userName
    		, @QueryParam("pageSize") Integer pageSize
    		, @QueryParam("shownPage") Integer shownPage
    		, @QueryParam("callbackUrl") String callbackUrl
    		, @QueryParam("act") String act
    		) {
    	/**context root : oiedatagateway
    	 * url-pattern : marketplace //web.xml
    	 * url : http://localhost:8080/oiedatagateway/marketplace/v1/{collection}/apijson/a=1&b=2&c=3
    	 * param : ?deliveryId=&datasetId=
    	 */	
    	
    	try {
    		System.out.println("\n================================================");
    		System.out.println("Call Service /{collection}/apijson/{fieldPairs}");
    		System.out.println("================================================\n");
    		
    		System.out.println("collection = "+collection);
    		System.out.println("deliveryId = "+deliveryId);
    		System.out.println("datasetId = "+datasetId);
    		System.out.println("fieldPairs = "+fieldPairs);
    		System.out.println("userId = "+userId);
    		System.out.println("userName = "+userName);
    		System.out.println("callbackUrl = "+callbackUrl);
    		
    		System.out.println("pageSize = "+pageSize);
    		System.out.println("shownPage = "+shownPage);
    		System.out.println("callbackUrl = "+callbackUrl);
    		System.out.println("act = "+act);
    		
    		String datasetIdStr = "";
    		if(datasetId != null) {
    			datasetIdStr = "datasetId="+datasetId;
    		}
    		
    		System.out.println("\n");
    		System.out.println(" >> Start checkDeliveryOperatingStatus_api");
    		// [2025-06-20] : add checkDeliveryOperatingStatus_api
    		Boolean checkDeliveryOperatingStatus = false;
    		String host = Configuration.getInstance().getValue("app.cbi.marketplace.url", "http://localhost:8080/dd_cubika-ai");
    		String url = host+"/checkDeliveryOperatingStatus_api.action"
    				+"?id="+deliveryId;
    		System.out.println(" >> url_checkDeliveryOperatingStatus_api : "+url);
    		System.out.println("\n");
    		
    		SendAPI sendAPI = new SendAPI();
    		List<String> headers_list = new ArrayList<String>();
    		
    		CloseableHttpClient httpClient = HttpClients.createDefault();
    		CloseableHttpResponse httpResponse = sendAPI.call_get(url, headers_list, httpClient);
    		
    		BufferedReader reader = new BufferedReader(new InputStreamReader(httpResponse.getEntity().getContent(), "UTF-8"));
			
			String inputLine;
			StringBuffer stringBuffer = new StringBuffer();
			while((inputLine = reader.readLine()) != null) {
				stringBuffer.append(inputLine);
			}
			reader.close();
			
			// print result
			//System.out.println(stringBuffer.toString());
			JSONObject json = new JSONObject(stringBuffer.toString());
    		System.out.println(json);
    		
    		JSONArray results = json.getJSONArray("results");
    		if (results != null && results.length() > 0) {
				for (int i = 0; i < results.length(); i++) {
					JSONObject jsonObject = results.getJSONObject(i);
					String json_deliveryId = jsonObject.getString("deliveryId");
					if(deliveryId.equalsIgnoreCase(json_deliveryId)) {
						String status = jsonObject.getString("status");
						if("open".equalsIgnoreCase(status)) {
							checkDeliveryOperatingStatus = true;
							break;
						}
					}
				}
    		}
			if(!checkDeliveryOperatingStatus) {
    			Response response = Response.status(200)
    					.entity("Outside of service hours.")
    					.type("text/plain")
    					.build();
    			return response;
    		}
    		
			System.out.println("\n");
    		System.out.println(" >> Start check saveActivityLog_api");
			// Callback saveActivityLog
    		if(callbackUrl != null && !"".equalsIgnoreCase(callbackUrl)) {
    			if(userName == null || "".equalsIgnoreCase(userName)) {
    				userName = "demo01";
    			}
        		//String host_activityLog = Configuration.getInstance().getValue("app.portal.marketplace.url", "http://localhost:8080/dd_cubika-ai");
    			String safeDecoded = URLDecoder.decode(callbackUrl.replace("+", "%2B"));
				String host_activityLog = safeDecoded;
        		String url_activityLog = host_activityLog+"/saveActivityLog_api.action"
        				+"?action=API"
        				+"&deliveryId="+deliveryId
        				+"&datasetId="+datasetId
        				+"&cookieUUID="+userId
        				+"&userName="+userName
        				+"&format=API%20JSON"
        				;
        		System.out.println(" >> url_saveActivityLog_api : "+url_activityLog);
				System.out.println("\n");
    			try (CloseableHttpClient httpClient_activityLog = HttpClients.createDefault()) {
    				CloseableHttpResponse httpResponse_activityLog = sendAPI.call_get(url_activityLog, headers_list, httpClient_activityLog);
    				//httpResponse_activityLog.close();
    			}
    		}
			
			// download file
    		
    		//version use main API 
//    		host = Configuration.getInstance().getValue("app.cbi.marketplace.url", "http://localhost:8080/dd_cubika-ai");
//    		url = host+"/datamarket/dataSetDetail_api.action"
//    				+"?deliveryId="+deliveryId
//    				+"&"+datasetIdStr
//    				+"&pageSize="+pageSize
//    				+"&shownPage="+shownPage
//    			
//    		;
    		
    		System.out.println("\n");
//    		System.out.println(" >> Start apijsonAPI");
//    		//version2
//    		host = Configuration.getInstance().getValue("app.cbi.marketplace.url", "http://localhost:8080/dd_cubika-ai");
//    		url = host+"/marketplace/v1/apijsonAPI.action"
//		    		+"?collection="+java.net.URLEncoder.encode(collection, "UTF-8").replace("+", "%20")
////		    		+"&year="+year
////		    		+"&tsic="+tsic
////		    		+"&description="+java.net.URLEncoder.encode(description, "UTF-8").replace("+", "%20")
//    				+"&deliveryId="+deliveryId
//    				+"&"+datasetIdStr
//    				+"&"+fieldPairs
//    				+"&userId="+userId
//    				+"&pageSize="+pageSize
//    				+"&shownPage="+shownPage
//    		;
//    		System.out.println(" >> url_apijsonAPI : "+url);
    		
    		System.out.println(" >> Start /delivery/v1/data.action");
    		url = host+"/delivery/v1/data.action"
    				+"?deliveryId="+deliveryId
    				+"&"+datasetIdStr
    				+"&page="+shownPage
    				+"&pageSize="+pageSize
    				;
    		System.out.println(" >> url /delivery/v1/data.action : "+url);
    		System.out.println("\n");
    		
    		String access_token = act;
    		String authorization = "Bearer " + access_token;
        	headers_list.add("Authorization:"+authorization);
    		
    		sendAPI = new SendAPI();
    		headers_list = new ArrayList<String>();
    		httpClient = HttpClients.createDefault();
    		String result = sendAPI.call_getJson(url, headers_list, httpClient);
    		
    		return Response.status(200).entity(result).build();
    		
    	} catch (Exception e1) {
    		e1.printStackTrace();
    		return Response.status(500).build();
    	}
    }
    
    
    
    /*-----------------------------------------------------------
     *  private
	 -----------------------------------------------------------*/
    private Response download(String fileFolder, String fileName) {   
	    String fileLocation = fileFolder + fileName;
	    log.debug(fileLocation);
	    Response response = null;
	    NumberFormat myFormat = NumberFormat.getInstance();
	      myFormat.setGroupingUsed(true);
	     
	    // Retrieve the file 
	    File file = new File(fileFolder + fileName);
	    System.out.println("process Download file : "+file.getAbsolutePath());
	    if (file.exists()) {
	      ResponseBuilder builder = Response.ok(file);
	      builder.header("Content-Disposition", "attachment; filename=" + file.getName());
	      response = builder.build();
	       
	      long file_size = file.length();
	           log.debug(String.format("Inside downloadFile==> fileName: %s, fileSize: %s bytes", 
	                fileName, myFormat.format(file_size)));
	    } else {
	    	System.err.println(String.format("Inside downloadFile==> FILE NOT FOUND: fileName: %s", 
	                fileName));
	       
	      response = Response.status(404).
	              entity("FILE NOT FOUND: " + fileLocation).
	              type("text/plain").
	              build();
	    }
	      
	    return response;
	}
    
    private void exportCSV(String result) throws Exception{
		
		
		//File file = new File("c:\\Temp\\nongfah_conver_log-180709-1807111111.log");
		File file = new File(dirName+fileName);
		if(!file.exists()){
			try {
				file.createNewFile();
			} catch (IOException e) {
				e.printStackTrace();
				
				return;
			}
		}
		
		BufferedWriter writer = null;
		
		try {
			writer = new BufferedWriter(new FileWriter(file));
			writer.write(result);
		} catch (IOException e) {
			e.printStackTrace();
			
			return;
		}
		
		try {
			writer.flush();
			writer.close();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

    public String mockupJsonString() {
		return "{\r\n"
				+ "    \"checklist\": [\r\n"
				+ "        {\r\n"
				+ "            \"content\": \"ชื่อโครงการ\",\r\n"
				+ "            \"content_code\": 101\r\n"
				+ "        },\r\n"
				+ "        {\r\n"
				+ "            \"content\": \"รายละเอียดหน่วยงาน\",\r\n"
				+ "            \"content_code\": 102\r\n"
				+ "        },\r\n"
				+ "        {\r\n"
				+ "            \"content\": \"สรุปมติการพิจารณาของคณะกรรมการบริหารและจัดหาระบบคอมพิวเตอร์ของหน่วยงาน (CIO) (ครั้งที่/วันที่)\",\r\n"
				+ "            \"content_code\": 103\r\n"
				+ "        },\r\n"
				+ "        {\r\n"
				+ "            \"content\": \"หลักการและเหตุผล (Problem Statement) และวัตถุประสงค์/เป้าหมายของโครงการ\",\r\n"
				+ "            \"content_code\": 104\r\n"
				+ "        },\r\n"
				+ "        {\r\n"
				+ "            \"content\": \"การวิเคราะห์ความสอดคล้องกับยุทธศาสตร์ชาติ และ ยุทธศาสตร์ ตร.\",\r\n"
				+ "            \"content_code\": 105\r\n"
				+ "        },\r\n"
				+ "        {\r\n"
				+ "            \"content\": \"วงเงินงบประมาณทั้งโครงการ (บาท)\",\r\n"
				+ "            \"content_code\": 201\r\n"
				+ "        },\r\n"
				+ "        {\r\n"
				+ "            \"content\": \"รายละเอียดค่าบำรุงรักษาโครงการ (Maintenance Service Agreement - MA) (ระบุ % ต่อปี และขอบเขตบริการ)\",\r\n"
				+ "            \"content_code\": 202\r\n"
				+ "        },\r\n"
				+ "        {\r\n"
				+ "            \"content\": \"ความแตกต่างระบบเดิม/ใหม่, ปริมาณงาน, ผู้ใช้งาน\",\r\n"
				+ "            \"content_code\": 301\r\n"
				+ "        },\r\n"
				+ "        {\r\n"
				+ "            \"content\": \"แผนการจัดการข้อมูล (Data Management): การนำเข้าข้อมูลเดิม, การจัดการข้อมูลใหม่\",\r\n"
				+ "            \"content_code\": 302\r\n"
				+ "        },\r\n"
				+ "        {\r\n"
				+ "            \"content\": \"สถาปัตยกรรมการจัดการองค์กร (Enterprise Architecture - EA)\",\r\n"
				+ "            \"content_code\": 303\r\n"
				+ "        },\r\n"
				+ "        {\r\n"
				+ "            \"content\": \"แผนผัง Diagram ของระบบ (ภาพรวม)\",\r\n"
				+ "            \"content_code\": 304\r\n"
				+ "        },\r\n"
				+ "        {\r\n"
				+ "            \"content\": \"รายการคอมพิวเตอร์ที่มีอยู่เดิม (จำนวน/ปีที่จัดหา)\\n -ฮาร์ดแวร์ (Hardware)\\n - ซอฟต์แวร์ (Software)\",\r\n"
				+ "            \"content_code\": 305\r\n"
				+ "        },\r\n"
				+ "        {\r\n"
				+ "            \"content\": \"รายการคอมพิวเตอร์ที่จัดหา\\n -ฮาร์ดแวร์ (Hardware)\\n - ซอฟต์แวร์ (Software)\",\r\n"
				+ "            \"content_code\": 306\r\n"
				+ "        },\r\n"
				+ "        {\r\n"
				+ "            \"content\": \"แนวทางการบูรณาการคอมพิวเตอร์ ที่มีอยู่เดิม และที่จัดหา\\n -ฮาร์ดแวร์ (Hardware)\\n - ซอฟต์แวร์ (Software)\",\r\n"
				+ "            \"content_code\": 307\r\n"
				+ "        },\r\n"
				+ "        {\r\n"
				+ "            \"content\": \"(ปรับปรุง) การอ้างอิงคุณลักษณะและราคากลางตามเกณฑ์ MDES ฉบับล่าสุด\",\r\n"
				+ "            \"content_code\": 308\r\n"
				+ "        },\r\n"
				+ "        {\r\n"
				+ "            \"content\": \"สถานที่ติดตั้งใช้งานระบบ/อุปกรณ์ 1\",\r\n"
				+ "            \"content_code\": 309\r\n"
				+ "        },\r\n"
				+ "        {\r\n"
				+ "            \"content\": \"การวิเคราะห์ความซ้ำซ้อนกับหน่วยงานอื่น (ตร. หรือ ส่วนราชการอื่น)\",\r\n"
				+ "            \"content_code\": 401\r\n"
				+ "        },\r\n"
				+ "        {\r\n"
				+ "            \"content\": \"แผนการเชื่อมโยงข้อมูลกับระบบสารสนเทศที่มีอยู่ (ภายใน ตร. และภายนอก)\",\r\n"
				+ "            \"content_code\": 402\r\n"
				+ "        },\r\n"
				+ "        {\r\n"
				+ "            \"content\": \"ที่มาของราคาและเหตุผล (กรณีไม่ใช้ราคากลาง MDES)\",\r\n"
				+ "            \"content_code\": 501\r\n"
				+ "        },\r\n"
				+ "        {\r\n"
				+ "            \"content\": \"ระยะเวลาดำเนินงาน (แผนงาน/ปฏิทิน)\",\r\n"
				+ "            \"content_code\": 502\r\n"
				+ "        },\r\n"
				+ "        {\r\n"
				+ "            \"content\": \"แผนการฝึกอบรม (หลักสูตร, วิธีการ, ค่าใช้จ่าย, จำนวนผู้เข้าอบรม)\",\r\n"
				+ "            \"content_code\": 503\r\n"
				+ "        },\r\n"
				+ "        {\r\n"
				+ "            \"content\": \"ความพร้อมของหน่วยงาน (ด้านบุคลากร/ด้านอื่น ๆ)\",\r\n"
				+ "            \"content_code\": 504\r\n"
				+ "        },\r\n"
				+ "        {\r\n"
				+ "            \"content\": \"การวิเคราะห์ความเสี่ยงของโครงการและแนวทางแก้ไข\",\r\n"
				+ "            \"content_code\": 505\r\n"
				+ "        },\r\n"
				+ "        {\r\n"
				+ "            \"content\": \"ผลผลิตของโครงการ (Output) (สิ่งที่ทำ/ส่งมอบ เช่น ระบบ, จำนวนรายงาน)\",\r\n"
				+ "            \"content_code\": 601\r\n"
				+ "        },\r\n"
				+ "        {\r\n"
				+ "            \"content\": \"ประโยชน์ที่จะได้รับ (Impact) (ผลกระทบระยะยาวต่อภารกิจ/ประชาชน)\",\r\n"
				+ "            \"content_code\": 602\r\n"
				+ "        },\r\n"
				+ "        {\r\n"
				+ "            \"content\": \"ตัวชี้วัดสัมฤทธิ์ผล (KPIs) (ต้องวัด Outcome/Impact ไม่ใช่แค่ Output)\",\r\n"
				+ "            \"content_code\": 603\r\n"
				+ "        },\r\n"
				+ "        {\r\n"
				+ "            \"content\": \"ตัวชี้วัดเชิงปริมาณ (เช่น การลดระยะเวลา xx%, การลดงบประมาณ xx บาท)\",\r\n"
				+ "            \"content_code\": 604\r\n"
				+ "        },\r\n"
				+ "        {\r\n"
				+ "            \"content\": \"ตัวชี้วัดเชิงคุณภาพ (เช่น การเพิ่มประสิทธิภาพ, ความพึงพอใจของผู้ใช้)\",\r\n"
				+ "            \"content_code\": 605\r\n"
				+ "        }\r\n"
				+ "    ]\r\n"
				+ "}";

	} 
    
    public static Response convertToJaxRsResponse(CloseableHttpResponse apacheResponse) throws IOException {
        if (apacheResponse == null) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).build();
        }

        // 1. Map the Status Code
        int statusCode = apacheResponse.getStatusLine().getStatusCode();
        ResponseBuilder builder = Response.status(statusCode);

        // 2. Map the Headers
        for (Header header : apacheResponse.getAllHeaders()) {
            // Avoid mapping transfer encoding headers manually to prevent corruption
            if (!header.getName().equalsIgnoreCase("Transfer-Encoding")) {
                builder.header(header.getName(), header.getValue());
            }
        }

        // 3. Map the Stream Entity
        HttpEntity entity = apacheResponse.getEntity();
        if (entity != null) {
            // Pass the raw content stream directly to the JAX-RS response
            InputStream contentStream = entity.getContent();
            builder.entity(contentStream);
        }

        return builder.build();
    }
    
	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	public String getDirName() {
		return dirName;
	}

	public void setDirName(String dirName) {
		this.dirName = dirName;
	}
	
}

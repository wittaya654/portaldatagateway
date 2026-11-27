package ddlg.api.rest;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.util.List;

import javax.ws.rs.core.Response;

import org.apache.http.Header;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import com.ddlg.utils.StringUtil;
import com.ddlg.webapp.infra.DDLGAction2;

public class SendAPI extends DDLGAction2 {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = -6995094042287048882L;
	private String url = null;
	
	public SendAPI() {
		isAPI = true;
	}

	@Override
	protected String _execute() throws Exception {
		isAPI = true;
		return returnFromAction(this.getClass().getName() + "._execute()", SUCCESS);
	}
	
	public String call_post(String url, List<String> headers, String s_body) throws JSONException {
		String result = null;
		CloseableHttpClient httpClient = HttpClients.createDefault();
		CloseableHttpResponse httpResponse = null;
		HttpPost httpPost = new HttpPost(url);
		
		httpPost.setHeader("Content-Type", "application/json");
		System.out.println("setHeader -> "+"Content-Type : application/json");
        if(headers != null && headers.size() > 0) {
        	for(String h : headers) {
        		String [] h_arr = StringUtil.split2Array(h, ":", false);
        		if(h_arr != null && h_arr.length == 2) {
        			httpPost.setHeader(h_arr[0].trim(), h_arr[1].trim());
        			System.out.println("setHeader -> "+h_arr[0].trim() +":"+ h_arr[1].trim());
        		}
        	}
        }
		
		try {
			System.out.println("\nRequest Body json : "+s_body);
		    final StringEntity entity = new StringEntity(s_body);
			httpPost.setEntity(entity);
			httpResponse = httpClient.execute(httpPost);
			
			System.out.println();
			
			System.out.println("\nRequest Message");
			System.out.println(httpPost.getRequestLine());
			for(Header header : httpPost.getAllHeaders()) {
				System.out.println(header.getName() + ":" + header.getValue());
			}
			
			System.out.println("\nResponse Message");
			System.out.println(httpResponse.getStatusLine());
			for(Header header : httpResponse.getAllHeaders()) {
				System.out.println(header.getName() + ":" + header.getValue());
			}
			
			BufferedReader reader = new BufferedReader(new InputStreamReader(httpResponse.getEntity().getContent(), "UTF-8"));
			
			String inputLine;
			StringBuffer response = new StringBuffer();
			while((inputLine = reader.readLine()) != null) {
				response.append(inputLine);
			}
			reader.close();
			
			// print result
			//System.out.println(response.toString());
			try {
				JSONObject json = new JSONObject(response.toString());
				result = json.toString();
			} catch (Exception e) {
				try {
					JSONArray json = new JSONArray(response.toString());
					result = json.toString();
				} catch (Exception e2) {
					result = response.toString();
				}
			}
			
		} catch (UnsupportedEncodingException e) {
			e.printStackTrace();
			
		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			try {
				httpClient.close();
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
		return result;
	}
	
	public CloseableHttpResponse call_get(String url, List<String> headers, CloseableHttpClient httpClient) throws JSONException {
		String result = null;
		//CloseableHttpClient httpClient = HttpClients.createDefault();
		CloseableHttpResponse httpResponse = null;
		HttpGet httpGet = new HttpGet(url);
		
		httpGet.setHeader("Content-Type", "application/json");
		System.out.println("setHeader -> "+"Content-Type : application/json");
		if(headers != null && headers.size() > 0) {
			for(String h : headers) {
				String [] h_arr = StringUtil.split2Array(h, ":", false);
				if(h_arr != null && h_arr.length == 2) {
					httpGet.setHeader(h_arr[0].trim(), h_arr[1].trim());
					System.out.println("setHeader -> "+h_arr[0].trim() +":"+ h_arr[1].trim());
				}
			}
		}
		
		try {
			httpResponse = httpClient.execute(httpGet);
			
			System.out.println();
			
			System.out.println("\nRequest Message");
			System.out.println(httpGet.getRequestLine());
			for(Header header : httpGet.getAllHeaders()) {
				System.out.println(header.getName() + ":" + header.getValue());
			}
			
			System.out.println("\nResponse Message");
			System.out.println(httpResponse.getStatusLine());
			for(Header header : httpResponse.getAllHeaders()) {
				System.out.println(header.getName() + ":" + header.getValue());
			}
			
			return httpResponse;
			
//			BufferedReader reader = new BufferedReader(new InputStreamReader(httpResponse.getEntity().getContent()));
		    
//			String inputLine;
//			StringBuffer response = new StringBuffer();
//			while((inputLine = reader.readLine()) != null) {
//				response.append(inputLine+ "\r\n");
//			}
//			reader.close();
			
//			JSONObject json = new JSONObject(response.toString());
//			result = json.toString();
			
//			try {
//				JSONObject json = new JSONObject(response.toString());
//				result = json.toString();
//			} catch (Exception e) {
//				try {
//					JSONArray json = new JSONArray(response.toString());
//					result = json.toString();
//				} catch (Exception e2) {
//					result = response.toString();
//				}
//			}
			
		} catch (UnsupportedEncodingException e) {
			e.printStackTrace();
			
		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			//try {
				//httpClient.close();
			//} catch (IOException e) {
			//	e.printStackTrace();
			//}
		}
		return null;
	}
	
	public String call_getJson(String url, List<String> headers, CloseableHttpClient httpClient) throws JSONException {
		String result = null;
		//CloseableHttpClient httpClient = HttpClients.createDefault();
		CloseableHttpResponse httpResponse = null;
		HttpGet httpGet = new HttpGet(url);
		
		httpGet.setHeader("Content-Type", "application/json");
		System.out.println("setHeader -> "+"Content-Type : application/json");
		if(headers != null && headers.size() > 0) {
			for(String h : headers) {
				String [] h_arr = StringUtil.split2Array(h, ":", false);
				if(h_arr != null && h_arr.length == 2) {
					httpGet.setHeader(h_arr[0].trim(), h_arr[1].trim());
					System.out.println("setHeader -> "+h_arr[0].trim() +":"+ h_arr[1].trim());
				}
			}
		}
		
		try {
			httpResponse = httpClient.execute(httpGet);
			
			System.out.println();
			
			System.out.println("\nRequest Message");
			System.out.println(httpGet.getRequestLine());
			for(Header header : httpGet.getAllHeaders()) {
				System.out.println(header.getName() + ":" + header.getValue());
			}
			
			System.out.println("\nResponse Message");
			System.out.println(httpResponse.getStatusLine());
			for(Header header : httpResponse.getAllHeaders()) {
				System.out.println(header.getName() + ":" + header.getValue());
			}
			
			//return httpResponse;
			
			BufferedReader reader = new BufferedReader(new InputStreamReader(httpResponse.getEntity().getContent()));
			
			String inputLine;
			StringBuffer response = new StringBuffer();
			while((inputLine = reader.readLine()) != null) {
				response.append(inputLine+ "\r\n");
			}
			reader.close();
			
			try {
				JSONObject json = new JSONObject(response.toString());
				result = json.toString();
			} catch (Exception e) {
				try {
					JSONArray json = new JSONArray(response.toString());
					result = json.toString();
				} catch (Exception e2) {
					result = response.toString();
				}
			}
			
		} catch (UnsupportedEncodingException e) {
			e.printStackTrace();
			
		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			try {
				httpClient.close();
				httpResponse.close();
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
		return result;
	}
	
	public String getUrl() {
		return url;
	}

	public void setUrl(String url) {
		this.url = url;
	}

	@Override
	public void prepare() throws Exception {
		// TODO Auto-generated method stub
		
	}
	
}

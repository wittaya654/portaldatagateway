package ddlg.util;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

import org.apache.commons.lang.StringUtils;
import org.w3c.dom.Document;
import org.xml.sax.InputSource;


//import sun.misc.BASE64Encoder;

public class Utils {

	public static final String CREATE_ROLE_COMPLETE = "CREATE_ROLE_COMPLETE";

	public static final String UPDATE_ROLE_COMPLETE = "UPDATE_ROLE_COMPLETE";

	public static final String DELETE_ROLE_COMPLETE = "DELETE_ROLE_COMPLETE";

	public static final String CREATE_USER_COMPLETE = "CREATE_USER_COMPLETE";

	public static final String UPDATE_USER_COMPLETE = "UPDATE_USER_COMPLETE";

	public static final String DELETE_USER_COMPLETE = "DELETE_USER_COMPLETE";

	public static final String CREATE_TRACKER_COMPLETE = "CREATE_TRACKER_COMPLETE";

	public static final String UPDATE_TRACKER_COMPLETE = "UPDATE_TRACKER_COMPLETE";

	public static final String DELETE_TRACKER_COMPLETE = "DELETE_TRACKER_COMPLETE";

	public static final String UPDATE_OPTION_COMPLETE = "UPDATE_OPTION_COMPLETE";

	public static final String UPDATE_PREFERENCE_COMPLETE = "UPDATE_PREFERENCE_COMPLETE";

	public static final String EXECUTE_BATCH_COMPLETE = "EXECUTE_BATCH_COMPLETE";

	public static final String EXECUTE_BATCH_FAIL = "EXECUTE_BATCH_FAIL";

	public static final String EXECUTE_BATCH_IMPORT_FAIL = "EXECUTE_BATCH_IMPORT_FAIL";

	public static final String EXECUTE_BATCH_BACKGROUND = "EXECUTE_BATCH_BACKGROUND";

	public static final String CREATE_MERCHANT_COMPLETE = "CREATE_MERCHANT_COMPLETE";

	public static final String UPDATE_MERCHANT_COMPLETE = "UPDATE_MERCHANT_COMPLETE";

	public static final String DELETE_MERCHANT_COMPLETE = "DELETE_MERCHANT_COMPLETE";

	public static final String CREATE_TERMINAL_COMPLETE = "CREATE_TERMINAL_COMPLETE";

	public static final String UPDATE_TERMINAL_COMPLETE = "UPDATE_TERMINAL_COMPLETE";

	public static final String DELETE_TERMINAL_COMPLETE = "DELETE_TERMINAL_COMPLETE";

	public static final String CREATE_KIOSK_COMPLETE = "CREATE_KIOSK_COMPLETE";

	public static final String UPDATE_KIOSK_COMPLETE = "UPDATE_KIOSK_COMPLETE";

	public static final String DELETE_KIOSK_COMPLETE = "DELETE_KIOSK_COMPLETE";

	
	public static String encrypt(String input) throws Exception {
		
		if(input == null) {
			return null;
		}
		
		try {
			// Obtain a message digest object.
			MessageDigest md = MessageDigest.getInstance("MD5");
			// Calculate the digest for the given file.
			byte[] buffer = input.getBytes();
			int length = buffer.length;
			md.update(buffer, 0, length);

			byte[] raw = md.digest();
			// Print out the digest in base64.
//			BASE64Encoder encoder = new BASE64Encoder();
//			String base64 = encoder.encode(raw);
			
			String base64 = new String(java.util.Base64.getMimeEncoder().encode(raw), StandardCharsets.UTF_8);
			
			return base64;
		} catch (Exception e) {
			throw e;
		}
	}

	public static String formatDate(Date date, String format) {
		SimpleDateFormat dateFormat = null;
		try {
			dateFormat = new SimpleDateFormat(format, Locale.US);

			return dateFormat.format(date);
		} catch (Exception e) {
			return "";
		}
	}
	
	public static String formatDateThai(Date date, String format) {
		SimpleDateFormat dateFormat = null;
		try {
			dateFormat = new SimpleDateFormat(format, Locale.US);
			Date tempDate = new Date(date.getTime());
			tempDate.setYear(tempDate.getYear()+543);
			return dateFormat.format(tempDate);
		} catch (Exception e) {
			return "";
		}
	}

	public static String formatThaiDate(Date date, String format) {
		SimpleDateFormat dateFormat = null;
		try {
			//dateFormat = new SimpleDateFormat(format, Locale.US);
			dateFormat = new SimpleDateFormat(format, new Locale("th","TH"));
			
			Calendar cal = Calendar.getInstance(new Locale("th","TH"));
			cal.setTime(date);			
			
			return dateFormat.format(cal.getTime());
		} catch (Exception e) {
			return "";
		}
	}
	
	public static Date parseDate(String dateTxt, String format) {
		try {
			SimpleDateFormat dateFormat = new SimpleDateFormat(format, Locale.US);
			return dateFormat.parse(dateTxt);
		} catch (Exception e) {
			return null;
		}
	}
	
	public static Date parseDateThai(String dateTxt, String format) {
		try {
			SimpleDateFormat dateFormat = new SimpleDateFormat(format, new Locale("th","TH"));
			return dateFormat.parse(dateTxt);
		} catch (Exception e) {
			return null;
		}
	}
	
	public static Date setYearDateTH(Date date){
		if(date != null){
			Calendar cal = Calendar.getInstance(Locale.US);
			cal.setTime(date);
			cal.add(Calendar.YEAR, 543);
			return cal.getTime();
		}
		return null;
	}

	public static String formatCurrency(double amount) {
		DecimalFormat decimalFormat = null;
		try {
			decimalFormat = new DecimalFormat("#,##0.00");
			return decimalFormat.format(amount);

		} catch (Exception e) {
			return "";
		}
	}

	public static String formatCurrencyNoComma(double amount) {
		DecimalFormat decimalFormat = null;
		try {
			decimalFormat = new DecimalFormat("###.00");
			return decimalFormat.format(amount);

		} catch (Exception e) {
			return "";
		}
	}

	
	public static InputStream convertStringToInputStream(String str){
		return convertStringToInputStream(str, "UTF-8");		
	}
	
	public static InputStream convertStringToInputStream(String str, String charset){
		byte[] bytes = null;
		try {
			bytes = str.getBytes(charset);
		} catch (UnsupportedEncodingException e) {
			e.printStackTrace();
		}
		return new ByteArrayInputStream(bytes);
	}
	
	public static String convertDocumentToString(Document doc) {
		TransformerFactory tf = TransformerFactory.newInstance();
		Transformer transformer;
		try {
			transformer = tf.newTransformer();
			// below code to remove XML declaration
			// transformer.setOutputProperty(OutputKeys.OMIT_XML_DECLARATION, "yes");
			StringWriter writer = new StringWriter();
			transformer.transform(new DOMSource(doc), new StreamResult(writer));
			String output = writer.getBuffer().toString();
			return output;
		} catch (TransformerException e) {
			e.printStackTrace();
		}
		return null;
	}
	 
	public static Document convertStringToDocument(String xmlStr) {
		DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance(); 
		DocumentBuilder builder; 
		try 
		{ 
			builder = factory.newDocumentBuilder(); 
			Document doc = builder.parse( new InputSource( new StringReader( xmlStr ) ) );
			return doc;
		} catch (Exception e) { 
			e.printStackTrace(); 
		}
		return null;
	}
	
	public static boolean arrayContains(String[] array, String value) {
		if(array != null && array.length>0)
			return Arrays.asList(array).contains(value);
		else
			return false;
	}
	
	public static String generateDocReceiveNumber(String depCode, String yearTH, int runningNo){
		
		/*
		 * params
		 * depCode = 01,02,03
		 * yearTH = 2558
		 * runningNo = 1,2,3...99999
		 * */
		depCode = "0"+depCode;
		yearTH = yearTH.substring(2);
		return depCode+"-"+yearTH+"-"+String.format("%07d", runningNo);
	}
	
	public static String isEmptySel(String selValue){
		return (selValue.equals("-1")?null:selValue);
	}
	
	public static String generateFullAddress(String addressNo, String provinceCode, String provinceName, String districtName, String subDistrictName, String zipcode){
		return generateAddress1(addressNo, provinceCode, subDistrictName)+" "+generateAddress2(provinceCode, provinceName, districtName, zipcode);
	}
	
	public static String generateAddress1(String addressNo, String provinceCode, String subDistrictName){
		String address1 = "";
		if(StringUtils.isNotEmpty(addressNo)){
			address1 += addressNo;
		}
		if(StringUtils.isNotEmpty(provinceCode)){
			if(provinceCode.equals("10")){
				if(StringUtils.isNotEmpty(subDistrictName)){
					address1 += " แขวง "+subDistrictName;
				}
			}else{
				if(StringUtils.isNotEmpty(subDistrictName)){
					address1 += " ตำบล "+subDistrictName;
				}
			}
		}
		return address1;
	}
	
	public static String generateAddress2(String provinceCode, String provinceName, String districtName, String zipcode){
		String address2 = "";
		if(StringUtils.isNotEmpty(provinceCode)){
			if(provinceCode.equals("10")){
				if(StringUtils.isNotEmpty(districtName)){
					address2 += " เขต "+districtName;
				}
			}else{
				if(StringUtils.isNotEmpty(districtName)){
					address2 += " อำเภอ "+districtName;
				}
			}
		}
		if(StringUtils.isNotEmpty(provinceName)){
			address2 += " จังหวัด "+provinceName;
		}
		if(StringUtils.isNotEmpty(zipcode)){
			address2 += " "+zipcode;
		}
		return address2;
	}
		
	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}

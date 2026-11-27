package com.ddlg.webapp.infra;

import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.apache.struts2.ServletActionContext;
import org.apache.struts2.interceptor.SessionAware;

import com.ddlg.webapp.infra.ActionSuper;
import com.opensymphony.xwork2.ActionContext;

import ddlg.util.DateTools;
import ddlg.util.DateUtil;
import ddlg.util.StringUtil;


@SuppressWarnings("serial")
public class DDLGAction extends ActionSuper implements SessionAware
{
    private HttpSession session;

    private String page;
    private String menu;
    private String informMessage;
    private DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy", Locale.ENGLISH);
    private DateFormat dateTimeFormat = new SimpleDateFormat("dd/MM/yyyy hh:mm:ss", Locale.ENGLISH);
    private DateFormat dateTimeFormatHH = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss", Locale.ENGLISH);
    private DateTools dateTools = new DateTools();
    private DecimalFormat currencyFormat = null;
    private DecimalFormat intFormat = null;
    private DecimalFormat intFormatComma = null;
    private String liId;
    private String parentId;
    private String version = "1.0";//Configuration.getInstance().getValue("m40.system.version", "0");;
    public static final SimpleDateFormat timeFormat = new SimpleDateFormat("HH:mm:ss", Locale.US);
    long startTime = -1L;
    long endTime = -1L;
    private String result;
    
    private String uuid;
    protected boolean isAPI = false;
    
    public String getUuid() {
		return uuid;
	}

	public void setUuid(String uuid) {
		this.uuid = uuid;
	}
	
	/*generate app version str: called by jsp to solve javascript cache problem*/
	public String _ver(){
		//return System.currentTimeMillis()+""; // must change this in production mode
		return Configuration.getInstance().getValue("m40.system.version", "1.0.0-PRD");
	}
	
	//---------- convert money to character ---------//
    private static  char fristBaht, fristStang; 
    private static  String baht, stang; 
    private static  int bLen, sLen; 
    private static  StringBuffer word; 
 // to make sure str meet our format, 
 // this str should be converted from double number in the format of xxx.xx 
 // this class won't check format of the number. 
     private static void getWord(String str){ 
         StringBuffer txt = new StringBuffer(); 
         word = new StringBuffer(); 
         int idx = str.indexOf("."); 
          
         if (idx == -1) 
         { 
             txt.append(str); 
             // prevent error from unwanted (stupid) zeros such as 00000001234.25 
             while(txt.length() > 1 && txt.charAt(0) == '0') 
                 txt.deleteCharAt(0); 
             baht = txt.toString();     
             fristBaht = baht.charAt(0);  
             stang = ""; 
         } else 
         { 
             txt.append(str.substring(0, idx)); 
             // prevent error from unwanted (stupid) zeros 
             while(txt.length() > 1 && txt.charAt(0) == '0') 
                 txt.deleteCharAt(0); 
             baht = txt.toString();    
             // make sure formatted number is xxx.xx before this 
             stang = str.substring(idx + 1, str.length() ); 
             fristBaht = baht.charAt(0); 
       // if stang is only a digit we need to append zero , case value 1.5 -> 1.50 
             if(stang.length() == 1) 
                 stang += "0"; 
      // remove unwanted zero , case value = x.0x so 01 is หนึ่ง not เอ็ด 
             if(stang.charAt(0) == '0')   
                 stang = "" + stang.charAt(1); 
         } 
         bLen = baht.length(); 
         sLen = stang.length(); 
         if(fristBaht != '0')
         { 
             int len = (baht.length()-1) / 6; 
             for (int i = 0; i <= len; i++) 
             { 
                 if(i < len)
                 { 
                     addBaht(baht.substring(0,baht.length() - ((len-i) * 6))); 
                     baht = baht.substring(baht.length() - ((len-i) * 6)); 
                     for (int j = i; j < len; j++) 
                     { 
                         word.append("ล้าน"); 
                     }                     
                 }else 
                     addBaht(baht); 
             } 
             word.append("บาท"); 
         } 
         if(sLen > 0 && stang.compareTo("0") != 0)
         { 
             addBaht(stang); 
             word.append("สตางค์"); 
         } 
     }//end getWord 
      
     private static void addBaht(String str)
     { 
         int countDown = str.length(); 
         int idxInc = 0; 
         while(countDown > 0)
         { 
              
             char g = str.charAt(idxInc); 
             if(g != '0')
             { 
                 increBaht(g,countDown,idxInc); 
             }//end if 
             countDown--; 
             idxInc++; 
         }//end while 
     } //end addBaht 
      
      
     private static void increBaht(char g, int CounDown, int idx)
     { 
         switch(g)
         { 
             case '1': 
                 if (CounDown == 1 && idx > 0) 
                     word.append("เอ็ด"); 
                 else if (CounDown > 2 || CounDown == 1) 
                     word.append("หนึ่ง"); 
                 break; 
                  
             case '2': 
                 if (CounDown != 2) 
                     word.append("สอง"); 
                 else 
                     word.append("ยี่"); 
                 break; 
                  
             case '3': word.append("สาม");break; 
             case '4': word.append("สี่");break; 
             case '5': word.append("ห้า");break; 
             case '6': word.append("หก");break; 
             case '7': word.append("เจ็ด");break; 
             case '8': word.append("แปด");break; 
             case '9': word.append("เก้า");break; 
         }//end switch1 
          
         switch(CounDown){ 
             case 2: word.append("สิบ");break; 
             case 3: word.append("ร้อย");break; 
             case 4: word.append("พัน");break; 
             case 5: word.append("หมื่น");break; 
             case 6: word.append("แสน");break; 
         }//end switch2 
     }//end increWord 
      
     public static String toBaht(String num)
     { 
         getWord(num); 
         return word.toString(); 
     }

     public static char getFristBaht() {
 		return fristBaht;
 	}

 	public static void setFristBaht(char fristBaht) {
 		DDLGAction.fristBaht = fristBaht;
 	}

 	public static char getFristStang() {
 		return fristStang;
 	}

 	public static void setFristStang(char fristStang) {
 		DDLGAction.fristStang = fristStang;
 	}

 	public static String getBaht() {
 		return baht;
 	}

 	public static void setBaht(String baht) {
 		DDLGAction.baht = baht;
 	}

 	public static String getStang() {
 		return stang;
 	}

 	public static void setStang(String stang) {
 		DDLGAction.stang = stang;
 	}

 	public static int getbLen() {
 		return bLen;
 	}

 	public static void setbLen(int bLen) {
 		DDLGAction.bLen = bLen;
 	}

 	public static int getsLen() {
 		return sLen;
 	}

 	public static void setsLen(int sLen) {
 		DDLGAction.sLen = sLen;
 	}

 	public static StringBuffer getWord() {
 		return word;
 	}

 	public static void setWord(StringBuffer word) {
 		DDLGAction.word = word;
 	}
 	
    //------------------------------------------------//
    
	public long startStopWatch(){
		
		uuid = UUID.randomUUID().toString();
    	startTime = System.currentTimeMillis();
//    	System.out.println("[StopWatch] started time : " + dateTimeFormat.format(DateTools.getCurrentDate()) + " at " + this.getClass().getSimpleName());
    	Date d = new Date();

    	//HttpServletRequest request = getHttpServletRequest();
    	//HttpSession httpSession = request.getSession();
    	//LoginForm form = (LoginForm) httpSession.getAttribute("loginForm");
    	//String userNameAndDeptCode = ", userName/deptCode : "+form.getUserName()+"/"+form.getUser().getDepartment().getCode();
    	
//    	log.info(" >> [StopWatch-Start : " + uuid + "], " + d.toLocaleString() + " - "  + this.getClass().getSimpleName() +userNameAndDeptCode);
    	
    	log.info("startStopWatch()...\n"
    			+ "==============================================================================================================================================\n"
    			+ " >> Thread = "+Thread.currentThread().getStackTrace()[2]+"\n"
    			+ " >> [StopWatch-Start] : uuid = " + uuid + ", " + d.toLocaleString() + " - "  + this.getClass().getSimpleName()+".Class\n"
    			+ "==============================================================================================================================================");
    	return startTime;
    }
    
    public long stopStopWatch(){
    	endTime = System.currentTimeMillis();
    	long elapse = endTime - startTime;
    	
    	//HttpServletRequest request = getHttpServletRequest();
    	//HttpSession httpSession = request.getSession();
    	//LoginForm form = (LoginForm) httpSession.getAttribute("loginForm");
    	//String userNameAndDeptCode = ", userName : "+form.getUserName()+", deptCode : "+form.getUser().getDepartment().getCode();
    	Date d = new Date();
    	if(startTime == -1){
    		//log.info(" >> [StopWatch-Error : " + uuid + "], " + d.toLocaleString() + " - " + this.getClass().getSimpleName() + ", StopWatch didn't start properly" +userNameAndDeptCode);
    		log.info("...stopStopWatch()\n"
    				+ "==============================================================================================================================================\n"
    				+ " >> [StopWatch-Error] : uuid = " + uuid + ", " + d.toLocaleString() + " - " + this.getClass().getSimpleName() +".Class\n"
        			+ "==============================================================================================================================================");
    	}else{
    		//System.out.println(" >> [StopWatch] Elapse time : " + elapse + " ms. [at " + this.getClass().getSimpleName() + "]");
    		//log.info(" >> [StopWatch-Elapse : " + uuid + "], " + d.toLocaleString() + " - "  + this.getClass().getSimpleName() + ", " + elapse + " ms." +userNameAndDeptCode);
    		log.info("...stopStopWatch()\n"
    				+ "==============================================================================================================================================\n"
    				+ " >> [StopWatch-Elapse] : uuid = " + uuid + ", " + d.toLocaleString() + " - "  + this.getClass().getSimpleName() +".Class, " + elapse + " ms.\n"
    				+ "==============================================================================================================================================");
    	}
    	return endTime;
    }
    
	public void setupSessionMenu(){
		if(getLiId() != null && getParentId() == null){
			getSession().setAttribute("liId", getLiId());
			getSession().removeAttribute("parentId");
			
		}else if(getLiId() != null && getParentId() != null){
			getSession().setAttribute("liId", getLiId());
			getSession().setAttribute("parentId", getParentId());
		}
	}
	
	public HttpServletRequest getHttpServletRequest(){
    	ActionContext ctx = ActionContext.getContext();  
        HttpServletRequest request =  (HttpServletRequest)ctx.get(ServletActionContext.HTTP_REQUEST);
        return request;
    }
    
    public HttpSession getSession()
    {
    	ActionContext ctx = ActionContext.getContext();  
        HttpServletRequest request =  (HttpServletRequest)ctx.get(ServletActionContext.HTTP_REQUEST);
        session = request.getSession (true);
        return session;
    }
    
    public String getDateStrTH(Date dateStr)
    {
    	int month = 0;
    	String monthStr = "";
    	String dateStrTH = "";
    	//System.out.println(">>>>>>>>> dateStr "+dateStr);
    	month = DateUtil.getMonth(dateStr);
    	if(month==1){monthStr = "มกราคม";}
    	else if(month==2){monthStr = "กุมภาพันธ์";}
    	else if(month==3){monthStr = "มีนาคม";}
    	else if(month==4){monthStr = "เมษายน";}
    	else if(month==5){monthStr = "พฤษภาคม";}
    	else if(month==6){monthStr = "มิถุนายน";}
    	else if(month==7){monthStr = "กรกฎาคม";}
    	else if(month==8){monthStr = "สิงหาคม";}
    	else if(month==9){monthStr = "กันยายน";}
    	else if(month==10){monthStr = "ตุลาคม";}
    	else if(month==11){monthStr = "พฤศจิกายน";}
    	else if(month==12){monthStr = "ธันวาคม";}
    	dateStrTH = DateUtil.getDate(dateStr) + " "+monthStr+" " +String.valueOf(DateUtil.getYear(dateStr)+543);
    	//System.out.println(">>>>>>>>> dateStrTH "+dateStrTH);
    	return dateStrTH;
    }
    public String getDateAndTimeStrTH(Date dateStr)
    {
    	String dateStrTH = "";
    	String dayStr = "";
    	String monthStr = "";
    	if(DateUtil.getDate(dateStr) < 10)
    		dayStr = "0"+String.valueOf(DateUtil.getDate(dateStr));
    	else
    		dayStr = String.valueOf(DateUtil.getDate(dateStr));
    	if(DateUtil.getMonth(dateStr) < 10)
    		monthStr = "0"+String.valueOf(DateUtil.getMonth(dateStr));
    	else
    		monthStr = String.valueOf(DateUtil.getMonth(dateStr));
    	dateStrTH = dayStr + "/"+monthStr+"/" +String.valueOf(DateUtil.getYear(dateStr)+543)+ " " + timeFormat.format(dateStr) ;
    	return dateStrTH;
    }

    public String getText(String aTextName)
    {
        String aKeyName = StringUtil.toString(aTextName).replaceAll(" ", "");
        return super.getText(aKeyName, aTextName);
    }
    
    public DecimalFormat getCurrencyFormat()
    {
        if (currencyFormat == null)
        {
            currencyFormat = new DecimalFormat();
            currencyFormat.setDecimalSeparatorAlwaysShown(true);
            currencyFormat.setMaximumFractionDigits(2);
            currencyFormat.setMinimumFractionDigits(2);
        }
        return currencyFormat;
    }
    public DecimalFormat getIntFormat()
    {
        if (intFormat == null)
        {
            intFormat = new DecimalFormat();
            intFormat.setDecimalSeparatorAlwaysShown(false);
            intFormat.setGroupingUsed(false);
        }
        return intFormat;
    }
    public static String getJavaScriptEncoded(String s) {
        char[] scriptChars = s.toCharArray();
        StringBuffer encodedScript = new StringBuffer();
        for (int i = 0; i < scriptChars.length; i++) {
            switch (scriptChars[i]) {
                case '\'':
            encodedScript.append("\\\'");
            break;
        case '\"':
            encodedScript.append("\\\"");
            break;
        case '\\':
            encodedScript.append("\\\\");
            break;
        case '\n':
            encodedScript.append("\\n");
                    break;
                default:
                    encodedScript.append(scriptChars[i]);
                    break;
            }
        }

        return encodedScript.toString();
   }
   
    public DecimalFormat getIntFormatComma()
    {
        if (intFormatComma == null)
        {
            intFormatComma = new DecimalFormat();
            intFormatComma.setDecimalSeparatorAlwaysShown(false);
            intFormatComma.setGroupingUsed(true);
            intFormatComma.setGroupingSize(3);
        }
        return intFormatComma;
    }

	public void setSession(Map<String, Object> arg0) {
		
	}
	
	public int getDay(Date d) {
		if (d == null) {
			return 0;
		}
		Calendar cal = Calendar.getInstance(Locale.US);
		cal.setTime(d);
		return cal.get(Calendar.DAY_OF_MONTH);
	}
	
	public int getMonth(Date d) {
		if (d == null) {
			return 0;
		}
		Calendar cal = Calendar.getInstance(Locale.US);
		cal.setTime(d);
		return cal.get(Calendar.MONTH) + 1;
	}

	public int getYear(Date d) {
		if (d == null) {
			return 0;
		}
		Calendar cal = Calendar.getInstance(Locale.US);
		cal.setTime(d);
		return cal.get(Calendar.YEAR);
	} 	

	public String getStrDate(Date d) {
		DateFormat strFormat = new SimpleDateFormat("yyyyMMdd", Locale.ENGLISH);
		return strFormat.format(d);
	}	
	
	public String formatThaiDate(Date date) {
		SimpleDateFormat dateFormat = null;
		try {
			dateFormat = new SimpleDateFormat("dd/MM/yyyy", Locale.ENGLISH);
			
			Calendar cal = Calendar.getInstance(Locale.ENGLISH);
			cal.setTime(date);
			cal.add(Calendar.YEAR, 543);
			
			return dateFormat.format(cal.getTime());
		} catch (Exception e) {
			return "";
		}
	}
	
	public boolean isLeapYear(String year){
		GregorianCalendar cal = new GregorianCalendar();
	      if(cal.isLeapYear(Integer.valueOf(year).intValue()))
	        return true;
	      else
	        return false;	
	}
	
	public String getStrYearMonth(Date d) {
		DateFormat strFormat = new SimpleDateFormat("yyyyMM", Locale.ENGLISH);
		return strFormat.format(d);
	}
	
	public String getStrYearMonthBudget(Date d) {
		//Plus next 3 months to current date.
		Calendar cal = Calendar.getInstance();
		cal.setTime(d);
		cal.add(Calendar.MONTH, 3);
		
		DateFormat strFormat = new SimpleDateFormat("yyyyMM", Locale.ENGLISH);
		return strFormat.format(cal.getTime());
	}
	
    public String getLiId() {
		return liId;
	}

	public void setLiId(String liId) {
		this.liId = liId;
	}

	public String getParentId() {
		return parentId;
	}

	public void setParentId(String parentId) {
		this.parentId = parentId;
	}
	
    public void setSession(HttpSession session)
    {
        this.session = session;
    }

    public DateFormat getDateFormat()
    {
        return dateFormat;
    }
    
    public void setDateFormat(DateFormat dateFormat)
    {
        this.dateFormat = dateFormat;
    }

    public DateTools getDateTools()
    {
        return dateTools;
    }
    public void setDateTools(DateTools dateTools)
    {
        this.dateTools = dateTools;
    }

    public void setCurrencyFormat(DecimalFormat currencyFormat)
    {
        this.currencyFormat = currencyFormat;
    }
    public void setIntFormatComma(DecimalFormat intFormatComma)
    {
        this.intFormatComma = intFormatComma;
    }
	public String getPage() {
		return page;
	}
	public void setPage(String page) {
		this.page = page;
	}
	public String getInformMessage() {
		return informMessage;
	}
	public void setInformMessage(String informMessage) {
		this.informMessage = informMessage;
	}

	public void setIntFormat(DecimalFormat intFormat)
    {
        this.intFormat = intFormat;
    }
	
	public String getMenu() {
		return menu;
	}
	
	public void setMenu(String menu) {
		this.menu = menu;
	}
	
	public String getStrYearPlusOne(String s) {
		return String.valueOf((Integer.parseInt(s) + 1));
	}
	
	public String getStrYearMinusOne(String s) {
		return String.valueOf((Integer.parseInt(s) - 1));
	}
	
	public String getBEYear(String s) {
		return String.valueOf((Integer.parseInt(s) + 543));
	}
	
	public String getBEYearMinusOne(String s) {
		return String.valueOf((Integer.parseInt(s) + 542));
	}
	
	protected String returnFromAction(String className, String msg){
		log.info("returning from " + className +".execute() with msg : " + msg);
		stopStopWatch();
		return msg;
	}

	public DateFormat getDateTimeFormat() {
		return dateTimeFormat;
	}

	public void setDateTimeFormat(DateFormat dateTimeFormat) {
		this.dateTimeFormat = dateTimeFormat;
	}

	public DateFormat getDateTimeFormatHH() {
		return dateTimeFormatHH;
	}

	public void setDateTimeFormatHH(DateFormat dateTimeFormatHH) {
		this.dateTimeFormatHH = dateTimeFormatHH;
	}
	
	// this use to debug
	public  String getHttpParamsStr(){
		String r="";
		Map map = getHttpServletRequest().getParameterMap();
		for (Object key : map.keySet()) {
			String keyStr = (String) key;
			String[] value = (String[]) map.get(keyStr);
			r+=((String) key + "=" + Arrays.toString(value) + ", ");
		}
		r+="\n";
		return r;
	}

	public String getResult() {
		return result;
	}

	public void setResult(String result) {
		this.result = result;
	}

	public boolean isAPI() {
		return isAPI;
	}

	public void setAPI(boolean isAPI) {
		this.isAPI = isAPI;
	}

//	public String getVersion() {
//		return version;
//	}
//
//	public void setVersion(String version) {
//		this.version = version;
//	}
	
//	public String getMonth(Date d) {
//		if (d == null) {
//			return null;
//		}
//		Calendar cal = Calendar.getInstance(Locale.US);
//		cal.setTime(d);
//		return String.valueOf(cal.get(Calendar.MONTH) + 1);
//	}
//
//	public String getYear(Date d) {
//		if (d == null) {
//			return null;
//		}
//		Calendar cal = Calendar.getInstance(Locale.US);
//		cal.setTime(d);
//		return String.valueOf(cal.get(Calendar.YEAR));
//	} 
}


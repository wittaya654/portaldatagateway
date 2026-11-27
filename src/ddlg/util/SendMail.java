package ddlg.util;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Properties;

import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.Multipart;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeBodyPart;
import javax.mail.internet.MimeMessage;
import javax.mail.internet.MimeMultipart;
import javax.mail.internet.MimeUtility;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;

import org.apache.commons.io.FileUtils;
import org.apache.commons.lang.RandomStringUtils;

import com.ddlg.webapp.infra.Configuration;

import ddlg.model.bean.FileEmailBean;



public class SendMail {
	public static void disableCertificateValidation() {
		// Create a trust manager that does not validate certificate chains
		TrustManager[] trustAllCerts = new TrustManager[] { new X509TrustManager() {

			@Override
			public void checkClientTrusted(java.security.cert.X509Certificate[] chain, String authType) throws CertificateException {
				// TODO Auto-generated method stub

			}

			@Override
			public void checkServerTrusted(java.security.cert.X509Certificate[] chain, String authType) throws CertificateException {
				// TODO Auto-generated method stub
			}

			@Override
			public X509Certificate[] getAcceptedIssuers() {
				return new X509Certificate[0];
			}

		} };

		// Ignore differences between given hostname and certificate hostname
		HostnameVerifier hv = new HostnameVerifier() {
			public boolean verify(String hostname, SSLSession session) {
				return true;
			}
		};

		// Install the all-trusting trust manager
		try {
			SSLContext sc = SSLContext.getInstance("SSL");
			sc.init(null, trustAllCerts, new SecureRandom());
			HttpsURLConnection.setDefaultSSLSocketFactory(sc.getSocketFactory());
			HttpsURLConnection.setDefaultHostnameVerifier(hv);
		} catch (Exception e) {
		}
	}



	public static void send_V2(String _from, String _to, String subject, String body
		, String username, String password
		, Boolean auth, Boolean starttls
		, String host, String port
	) throws Exception {
		
		String mailSmtpAuth = "false";
		if(auth) {
			mailSmtpAuth = "true";
		}
		String mailSmtpStarttlsEnable = "false";
		if(starttls) {
			mailSmtpStarttlsEnable = "true";
		}
		
		Properties properties = new Properties();
//		properties.put("mail.smtp.auth", "true");
//        properties.put("mail.smtp.starttls.enable", "true");
        properties.put("mail.smtp.auth", mailSmtpAuth);
        properties.put("mail.smtp.starttls.enable", mailSmtpStarttlsEnable);
        properties.put("mail.smtp.ssl.enable", "true");
//        properties.put("mail.smtp.socketFactory.port","465");
//        properties.put("mail.smtp.socketFactory.class","javax.net.ssl.SSLSocketFactory");
//        properties.put("mail.smtp.host", "smtps.kmutt.ac.th");
//        properties.put("mail.smtp.host", "smtp.gmail.com");
//        properties.put("mail.smtp.host", "smtp.office365.com");
        properties.put("mail.smtp.host", host);
//        properties.put("mail.smtp.ssl.trust","smtp.office365.com");
//        properties.put("mail.smtp.port", "465");
//        properties.put("mail.smtp.port", "587");
        properties.put("mail.smtp.port", port);
        
		Session session = Session.getDefaultInstance(properties, new javax.mail.Authenticator() {
			protected PasswordAuthentication getPasswordAuthentication() {
				return new PasswordAuthentication(username, password);
			}
		});

		try {

			Message message = new MimeMessage(session);
			 session.setDebug(true);
			message.setFrom(new InternetAddress(_from));
			message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(_to));
			message.setSubject(subject);
			message.setText(body);

			System.out.println(">>>>>> 1. Send Email...");
			Transport.send(message);
			System.out.println(">>>>>> 2. ...End Send Email");
			
		} catch (MessagingException e) {
			throw e;
		}
	}
	
	public String send_V3(String _from, String _to, String subject, String body
			, String username, String password
			, Boolean auth, Boolean starttls
			, String host, String port
	) throws Exception {
		
		String msg = "";
		String mailSmtpAuth = "false";
		if(auth) {
			mailSmtpAuth = "true";
		}
		String mailSmtpStarttlsEnable = "false";
		if(starttls) {
			mailSmtpStarttlsEnable = "true";
		}
		
		Properties props = new Properties();
	    props.put("mail.smtp.host", host);
	    props.put("mail.smtp.port", port);
	    props.put("mail.smtp.auth", mailSmtpAuth);
	    props.put("mail.smtp.starttls.enable", mailSmtpStarttlsEnable);
	    
	    Session session = Session.getInstance(props, null);
	    
		try {
			
			Message message = new MimeMessage(session);
			session.setDebug(true);
			message.setFrom(new InternetAddress(_from));
			message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(_to));
			message.setSubject(subject);
			message.setSentDate(new Date());
			//message.setText(body);
			
			MimeBodyPart messageBodyPart = new MimeBodyPart();
			
			//fill message
			//messageBodyPart.setText(body, "UTF-8");
			messageBodyPart.setContent(body, "text/html; charset=utf-8");
//			messageBodyPart.setText(body, "UTF-8");
			
			Multipart multipart = new MimeMultipart();
            multipart.addBodyPart(messageBodyPart);
            
            // attachments
//            String[] attachFiles = new String[1];
//            //attachFiles[0] = "c:/test/front_id.jpg";
//            //attachFiles[0] = "C:\\test\\25640099หนังสือ.pdf";
//            attachFiles[0] = "C:\\test\\ตัวอย่างเอกสาร.pdf";
//            
//            if (attachFiles != null && attachFiles.length > 0) {
//                for (String filePath : attachFiles) {
//                	String base64String = base64Encoder(filePath);
//                	System.out.println("base64String : "+base64String);
//                	
//                	//แปลง base64 -> image ครับ
//                    byte[] byteArray = Base64.getDecoder().decode(base64String);
//
//                    FileOutputStream fos = new FileOutputStream("/test/11.pdf");
//                    fos.write(byteArray);
//                    fos.close();
//                }
//            }
//            
//            // adds attachments
//            if (attachFiles != null && attachFiles.length > 0) {
//                for (String filePath : attachFiles) {
//                    MimeBodyPart attachPart = new MimeBodyPart();
//     
//                    try {
//                        attachPart.attachFile(filePath);
//                    } catch (IOException ex) {
//                        ex.printStackTrace();
//                    }
//     
//                    multipart.addBodyPart(attachPart);
//                }
//            }
            
            message.setContent(multipart);
            
			System.out.println(">>>>>> 1. Send Email...");
			Transport.send(message, username, password);
	        System.out.println(">>>>>> 2. ...End Send Email");
			
	        msg = "Send Success";
	        
		} catch (MessagingException e) {
			System.out.println("send failed, exception: " + e);
			msg = "Send Error"+e.getMessage();
		}
		return msg;
	}
	
	public String send_V4(String _from, String _to, String subject, String body
			, String username, String password
			, Boolean auth, Boolean starttls
			, String host, String port
			, List<FileEmailBean> attachments
			) throws Exception {
		
		String msg = "";
		String mailSmtpAuth = "false";
		if(auth) {
			mailSmtpAuth = "true";
		}
		String mailSmtpStarttlsEnable = "false";
		if(starttls) {
			mailSmtpStarttlsEnable = "true";
		}
		
		Properties props = new Properties();
		props.put("mail.smtp.host", host);
		props.put("mail.smtp.port", port);
		props.put("mail.smtp.auth", mailSmtpAuth);
		props.put("mail.smtp.starttls.enable", mailSmtpStarttlsEnable);
		
		Session session = Session.getInstance(props, null);
		
		try {
			
			Message message = new MimeMessage(session);
			session.setDebug(true);
			message.setFrom(new InternetAddress(_from));
			message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(_to));
			message.setSubject(MimeUtility.encodeText(subject, "utf-8", "B"));
			message.setSentDate(new Date());
			//message.setText(body);
			
			MimeBodyPart messageBodyPart = new MimeBodyPart();
			
			//fill message
			//messageBodyPart.setText(body, "UTF-8");
			messageBodyPart.setContent(body, "text/html; charset=utf-8");
//			messageBodyPart.setText(body, "UTF-8");
			
			Multipart multipart = new MimeMultipart();
			multipart.addBodyPart(messageBodyPart);
			
			if(attachments != null && attachments.size() > 0) {
				String[] attachFiles = new String[attachments.size()];
				int i=0;
				for(FileEmailBean attachFileBean : attachments) {
	            	// แปลง base64 -> image ครับ
					byte[] byteArray = Base64.getDecoder().decode(attachFileBean.getBase64());

					Date date = new Date();
					String yyyyMMdd_HHmmss_stamp = new SimpleDateFormat("yyyyMMdd", Locale.US).format(date)+new SimpleDateFormat("HHmmss", Locale.US).format(date)+RandomStringUtils.random(15, false, true);
					String fileName = getFilenameWithoutExstension(attachFileBean.getFileName())+"-"+yyyyMMdd_HHmmss_stamp+"."+getExstension(attachFileBean.getFileName());
					
					String filePath = Configuration.getInstance().getValue("app.cra.filePath", "/opt/cubika-email");
					
					FileOutputStream fos = new FileOutputStream(filePath+"/"+fileName);
					fos.write(byteArray);
					fos.close();
					
					attachFiles[i] = filePath+"/"+fileName;
					
					i++;
				}
	            
	            // adds attachments
	            if (attachFiles != null && attachFiles.length > 0) {
	                for (String filePath : attachFiles) {
	                    MimeBodyPart attachPart = new MimeBodyPart();
	     
	                    try {
	                        attachPart.attachFile(filePath);
	                    } catch (IOException ex) {
	                        ex.printStackTrace();
	                    }
	     
	                    multipart.addBodyPart(attachPart);
	                }
	            }
			}
			
			message.setContent(multipart);
			
			System.out.println(">>>>>> 1. Send Email...");
			Transport.send(message, username, password);
			System.out.println(">>>>>> 2. ...End Send Email");
			
			msg = "Send Success";
			
		} catch (MessagingException e) {
			System.out.println("send failed, exception: " + e);
			msg = "Send Error"+e.getMessage();
		}
		return msg;
	}
	
	public String getFilenameWithoutExstension(String filename) {
        int pos = filename.lastIndexOf(".");
        if (pos >= 0 && pos < filename.length()) {
            return filename.substring(0, pos);
        } else {
            return "";
        }
    }
	
	public String getExstension(String filename) {
		int pos = filename.lastIndexOf(".");
		if (pos >= 0 && pos < filename.length()) {
			return filename.substring(pos+1);
		} else {
			return "";
		}
	}
	
	public String base64Encoder(String fileUrl) {
		String encodedString = "";
		try {
			//File filePath =  new File("C:\\essaf\\ThaiID\\photo.jpg");
			File filePath =  new File(fileUrl);
			
			double bytes = filePath.length();
			double kilobytes = (bytes / 1024);
			
			byte[] fileContent = FileUtils.readFileToByteArray(new File(filePath.getAbsolutePath()));
			encodedString = Base64.getEncoder().encodeToString(fileContent);
		} catch (IOException e) {
			e.printStackTrace();
		}
		return encodedString;
	}
	
	public static void main(String[] args) throws Exception {
		
		//disableCertificateValidation();
//		send("baggiony5@gmail.com", "bawant@msn.com", "subject1", "body1");
		
//		String user = "noreply.botsupport@ddlg-corp.com";
//		String password = "K7e3fofz";
//		Boolean auth = true;
//		Boolean starttls = true;
//		String host = "smtp.office365.com";
//		String port = "587";
//		send_V2("noreply.botsupport@ddlg-corp.com", "wittaya.a@ddlghq.com", "Testing Subject", "Dear Mail Crawler"
//			, user, password
//			, auth, starttls
//			, host, port
//		);
		
		
//		Properties props = new Properties();
//	    props.put("mail.smtp.host", "smtp.office365.com");
//	    props.put("mail.smtp.starttls.enable", "true");
//	    
//	    Session session = Session.getInstance(props, null);
//
//	    System.out.println(">>>>>> JavaMail");
//	    System.out.println(">>>>>> smtp.office365.com");
//	    System.out.println(">>>>>> mail.smtp.starttls.enable:true");
//	    
//	    try {
//	        MimeMessage msg = new MimeMessage(session);
//	        msg.setFrom("noreply.botsupport@ddlg-corp.com");
//	        msg.setRecipients(Message.RecipientType.TO, "wittaya.a@ddlghq.com");
//	        msg.setSubject("JavaMail hello world example");
//	        msg.setSentDate(new Date());
//	        msg.setText("Hello, world!\n");
//	        
//	        System.out.println(">>>>>> From:noreply.botsupport@ddlg-corp.com");
//	        System.out.println(">>>>>> To:wittaya.a@ddlghq.com");
//	        System.out.println(">>>>>> Subject:JavaMail hello world example");
//	        System.out.println(">>>>>> Text:Hello, world!\\n");
//	        
//	        System.out.println(">>>>>> 1. Send Email...");
//	        
//	        Transport.send(msg, "noreply.botsupport@ddlg-corp.com", "K7e3fofz");
//	        
//	        System.out.println(">>>>>> 2. ...End Send Email");
//	        
//	    } catch (MessagingException mex) {
//	        System.out.println("send failed, exception: " + mex);
//	    }
		
		SendMail sendMail = new SendMail();
		String _from = "noreply.botsupport@ddlg-corp.com";
		String _to = "wittaya.a@ddlghq.com";
		String subject = "Testing Subject";
		String body = "Dear Mail Crawler";
		String user = "noreply.botsupport@ddlg-corp.com";
		String password = "K7e3fofz";
		Boolean auth = true;
		Boolean starttls = true;
		String host = "smtp.office365.com";
		String port = "587";
		sendMail.send_V3(
			_from, _to
			, subject, body
			, user, password
			, auth, starttls
			, host, port
		);
	}
}

package ddlg.model.bean;

import java.io.Serializable;
import java.util.List;

public class EmailBean implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	String from = "";
	String to = "";
	String subject = "";
	String body = "";
	String username = "";
	String password = "";
	Boolean auth;
	Boolean starttls; 
	String host = "";
	String port = "";
	List<FileEmailBean> attachments;
	public String getFrom() {
		return from;
	}
	public void setFrom(String from) {
		this.from = from;
	}
	public String getTo() {
		return to;
	}
	public void setTo(String to) {
		this.to = to;
	}
	public String getSubject() {
		return subject;
	}
	public void setSubject(String subject) {
		this.subject = subject;
	}
	public String getBody() {
		return body;
	}
	public void setBody(String body) {
		this.body = body;
	}
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	
	public Boolean getAuth() {
		return auth;
	}
	public void setAuth(Boolean auth) {
		this.auth = auth;
	}
	public Boolean getStarttls() {
		return starttls;
	}
	public void setStarttls(Boolean starttls) {
		this.starttls = starttls;
	}
	public String getHost() {
		return host;
	}
	public void setHost(String host) {
		this.host = host;
	}
	public String getPort() {
		return port;
	}
	public void setPort(String port) {
		this.port = port;
	}
	public List<FileEmailBean> getAttachments() {
		return attachments;
	}
	public void setAttachments(List<FileEmailBean> attachments) {
		this.attachments = attachments;
	}
	
}
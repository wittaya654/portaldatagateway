package ddlg.model.bean;

import java.io.Serializable;

public class ReadDataBean implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String userUuId = "";
	private String redirectUrl = "";
	
	
	public String getUserUuId() {
		return userUuId;
	}
	public void setUserUuId(String userUuId) {
		this.userUuId = userUuId;
	}
	public String getRedirectUrl() {
		return redirectUrl;
	}
	public void setRedirectUrl(String redirectUrl) {
		this.redirectUrl = redirectUrl;
	}
	
}
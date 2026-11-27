package ddlg.model.bean;

import java.io.Serializable;

@SuppressWarnings("serial")
public class FileEmailBean implements Serializable {
	
	String fileName = "";
	String base64 = "";
	public String getFileName() {
		return fileName;
	}
	public void setFileName(String fileName) {
		this.fileName = fileName;
	}
	public String getBase64() {
		return base64;
	}
	public void setBase64(String base64) {
		this.base64 = base64;
	}
	
}
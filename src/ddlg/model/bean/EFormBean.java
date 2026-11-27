package ddlg.model.bean;

import java.io.Serializable;

public class EFormBean implements Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = -5773587163122523409L;
	
	//COMMON
	String companyName = "";
	String certifyThat = "";
	String workInPosition = "";
	String employeeIdentification = "";
	String operateSinceDay = "";
	String operateSinceMonth = "";
	String operateSinceYear = "";
	String regularSalaryRate = "";
	String currency = "";
	String issuedDate = "";
	String esignCode = "";
	String sign = "";
	String signPosition = "";
	
	//EForm01
	String letterOfGuaranteeFor = "";
		
	//EForm02
	String certificateContinuingEducation = "";
	String department = "";
	
	public String getCompanyName() {
		return companyName;
	}
	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}
	public String getCertifyThat() {
		return certifyThat;
	}
	public void setCertifyThat(String certifyThat) {
		this.certifyThat = certifyThat;
	}
	public String getWorkInPosition() {
		return workInPosition;
	}
	public void setWorkInPosition(String workInPosition) {
		this.workInPosition = workInPosition;
	}
	public String getEmployeeIdentification() {
		return employeeIdentification;
	}
	public void setEmployeeIdentification(String employeeIdentification) {
		this.employeeIdentification = employeeIdentification;
	}
	public String getOperateSinceDay() {
		return operateSinceDay;
	}
	public void setOperateSinceDay(String operateSinceDay) {
		this.operateSinceDay = operateSinceDay;
	}
	public String getOperateSinceMonth() {
		return operateSinceMonth;
	}
	public void setOperateSinceMonth(String operateSinceMonth) {
		this.operateSinceMonth = operateSinceMonth;
	}
	public String getOperateSinceYear() {
		return operateSinceYear;
	}
	public void setOperateSinceYear(String operateSinceYear) {
		this.operateSinceYear = operateSinceYear;
	}
	public String getRegularSalaryRate() {
		return regularSalaryRate;
	}
	public void setRegularSalaryRate(String regularSalaryRate) {
		this.regularSalaryRate = regularSalaryRate;
	}
	public String getIssuedDate() {
		return issuedDate;
	}
	public void setIssuedDate(String issuedDate) {
		this.issuedDate = issuedDate;
	}
	public String getSign() {
		return sign;
	}
	public void setSign(String sign) {
		this.sign = sign;
	}
	public String getSignPosition() {
		return signPosition;
	}
	public void setSignPosition(String signPosition) {
		this.signPosition = signPosition;
	}
	public String getCurrency() {
		return currency;
	}
	public void setCurrency(String currency) {
		this.currency = currency;
	}
	public String getEsignCode() {
		return esignCode;
	}
	public void setEsignCode(String esignCode) {
		this.esignCode = esignCode;
	}
	public String getLetterOfGuaranteeFor() {
		return letterOfGuaranteeFor;
	}
	public void setLetterOfGuaranteeFor(String letterOfGuaranteeFor) {
		this.letterOfGuaranteeFor = letterOfGuaranteeFor;
	}
	public String getCertificateContinuingEducation() {
		return certificateContinuingEducation;
	}
	public void setCertificateContinuingEducation(String certificateContinuingEducation) {
		this.certificateContinuingEducation = certificateContinuingEducation;
	}
	public String getDepartment() {
		return department;
	}
	public void setDepartment(String department) {
		this.department = department;
	}
	
}
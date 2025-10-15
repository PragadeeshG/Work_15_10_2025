package com.test1;

public class CustomRecsManagementSysResponse {
	private Integer customRmsId;
	private String customRmsOwner;
	private boolean activeAccount;
	private Integer customRmsTypeId;
	private String customRmsType;
	private String customRmsStatus;
	private Integer customRmsDescription;
	private Integer authorizerCount;
	private String authCountry;
	private Integer authRegionCode;
	private String exceptions;
	private String status;
	private String remarks;

	public CustomRecsManagementSysResponse() {

	}

	public CustomRecsManagementSysResponse(Integer customRmsId, String customRmsOwner, boolean activeAccount,
			Integer customRmsTypeId, String customRmsType, String customRmsStatus, Integer customRmsDescription,
			Integer authorizerCount, String authCountry, Integer authRegionCode, String exceptions, String status,
			String remarks) {
		super();
		this.customRmsId = customRmsId;
		this.customRmsOwner = customRmsOwner;
		this.activeAccount = activeAccount;
		this.customRmsTypeId = customRmsTypeId;
		this.customRmsType = customRmsType;
		this.customRmsStatus = customRmsStatus;
		this.customRmsDescription = customRmsDescription;
		this.authorizerCount = authorizerCount;
		this.authCountry = authCountry;
		this.authRegionCode = authRegionCode;
		this.exceptions = exceptions;
		this.status = status;
		this.remarks = remarks;
	}

	public Integer getCustomRmsId() {
		return customRmsId;
	}

	public void setCustomRmsId(Integer customRmsId) {
		this.customRmsId = customRmsId;
	}

	public String getCustomRmsOwner() {
		return customRmsOwner;
	}

	public void setCustomRmsOwner(String customRmsOwner) {
		this.customRmsOwner = customRmsOwner;
	}

	public boolean isActiveAccount() {
		return activeAccount;
	}

	public void setActiveAccount(boolean activeAccount) {
		this.activeAccount = activeAccount;
	}

	public Integer getCustomRmsTypeId() {
		return customRmsTypeId;
	}

	public void setCustomRmsTypeId(Integer customRmsTypeId) {
		this.customRmsTypeId = customRmsTypeId;
	}

	public String getCustomRmsType() {
		return customRmsType;
	}

	public void setCustomRmsType(String customRmsType) {
		this.customRmsType = customRmsType;
	}

	public String getCustomRmsStatus() {
		return customRmsStatus;
	}

	public void setCustomRmsStatus(String customRmsStatus) {
		this.customRmsStatus = customRmsStatus;
	}

	public Integer getCustomRmsDescription() {
		return customRmsDescription;
	}

	public void setCustomRmsDescription(Integer customRmsDescription) {
		this.customRmsDescription = customRmsDescription;
	}

	public Integer getAuthorizerCount() {
		return authorizerCount;
	}

	public void setAuthorizerCount(Integer authorizerCount) {
		this.authorizerCount = authorizerCount;
	}

	public String getAuthCountry() {
		return authCountry;
	}

	public void setAuthCountry(String authCountry) {
		this.authCountry = authCountry;
	}

	public Integer getAuthRegionCode() {
		return authRegionCode;
	}

	public void setAuthRegionCode(Integer authRegionCode) {
		this.authRegionCode = authRegionCode;
	}

	public String getExceptions() {
		return exceptions;
	}

	public void setExceptions(String exceptions) {
		this.exceptions = exceptions;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

}

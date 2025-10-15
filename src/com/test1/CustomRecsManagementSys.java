package com.test1;

public class CustomRecsManagementSys {
	private Integer enterpriseCode;
	private Integer customRmsCode;
	private String customRmsCodePosition;
	private String customRmsCodeLength;
	private String customRmsDigitsPosition;
	private String customRmsDigitsLength;
	private boolean fileHoldingPosition;
	private String fileLength;
	private String requiredMetaPosition;
	private String requiredMetaLength;
	private String delAllowed;
	private String forceDel;
	private String purgesSpaceName;
	private String futureDatedCode;

	public CustomRecsManagementSys() {

	}

	public CustomRecsManagementSys(Integer enterpriseCode, Integer customRmsCode, String customRmsCodePosition,
			String customRmsCodeLength, String customRmsDigitsPosition, String customRmsDigitsLength,
			boolean fileHoldingPosition, String fileLength, String requiredMetaPosition, String requiredMetaLength,
			String delAllowed, String forceDel, String purgesSpaceName, String futureDatedCode) {
		super();
		this.enterpriseCode = enterpriseCode;
		this.customRmsCode = customRmsCode;
		this.customRmsCodePosition = customRmsCodePosition;
		this.customRmsCodeLength = customRmsCodeLength;
		this.customRmsDigitsPosition = customRmsDigitsPosition;
		this.customRmsDigitsLength = customRmsDigitsLength;
		this.fileHoldingPosition = fileHoldingPosition;
		this.fileLength = fileLength;
		this.requiredMetaPosition = requiredMetaPosition;
		this.requiredMetaLength = requiredMetaLength;
		this.delAllowed = delAllowed;
		this.forceDel = forceDel;
		this.purgesSpaceName = purgesSpaceName;
		this.futureDatedCode = futureDatedCode;
	}

	public Integer getEnterpriseCode() {
		return enterpriseCode;
	}

	public void setEnterpriseCode(Integer enterpriseCode) {
		this.enterpriseCode = enterpriseCode;
	}

	public Integer getCustomRmsCode() {
		return customRmsCode;
	}

	public void setCustomRmsCode(Integer customRmsCode) {
		this.customRmsCode = customRmsCode;
	}

	public String getCustomRmsCodePosition() {
		return customRmsCodePosition;
	}

	public void setCustomRmsCodePosition(String customRmsCodePosition) {
		this.customRmsCodePosition = customRmsCodePosition;
	}

	public String getCustomRmsCodeLength() {
		return customRmsCodeLength;
	}

	public void setCustomRmsCodeLength(String customRmsCodeLength) {
		this.customRmsCodeLength = customRmsCodeLength;
	}

	public String getCustomRmsDigitsPosition() {
		return customRmsDigitsPosition;
	}

	public void setCustomRmsDigitsPosition(String customRmsDigitsPosition) {
		this.customRmsDigitsPosition = customRmsDigitsPosition;
	}

	public String getCustomRmsDigitsLength() {
		return customRmsDigitsLength;
	}

	public void setCustomRmsDigitsLength(String customRmsDigitsLength) {
		this.customRmsDigitsLength = customRmsDigitsLength;
	}

	public boolean isFileHoldingPosition() {
		return fileHoldingPosition;
	}

	public void setFileHoldingPosition(boolean fileHoldingPosition) {
		this.fileHoldingPosition = fileHoldingPosition;
	}

	public String getFileLength() {
		return fileLength;
	}

	public void setFileLength(String fileLength) {
		this.fileLength = fileLength;
	}

	public String getRequiredMetaPosition() {
		return requiredMetaPosition;
	}

	public void setRequiredMetaPosition(String requiredMetaPosition) {
		this.requiredMetaPosition = requiredMetaPosition;
	}

	public String getRequiredMetaLength() {
		return requiredMetaLength;
	}

	public void setRequiredMetaLength(String requiredMetaLength) {
		this.requiredMetaLength = requiredMetaLength;
	}

	public String getDelAllowed() {
		return delAllowed;
	}

	public void setDelAllowed(String delAllowed) {
		this.delAllowed = delAllowed;
	}

	public String getForceDel() {
		return forceDel;
	}

	public void setForceDel(String forceDel) {
		this.forceDel = forceDel;
	}

	public String getPurgesSpaceName() {
		return purgesSpaceName;
	}

	public void setPurgesSpaceName(String purgesSpaceName) {
		this.purgesSpaceName = purgesSpaceName;
	}

	public String getFutureDatedCode() {
		return futureDatedCode;
	}

	public void setFutureDatedCode(String futureDatedCode) {
		this.futureDatedCode = futureDatedCode;
	}

}

package com.org.XML_JSON;

import java.util.List;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlElementWrapper;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlRootElement;
@JacksonXmlRootElement(localName="user_service")
public class User_Service {
	private String userCRN ;
	private String corpCRN;
	private String statusCode ;
	private String message;	
	
public String getUserCRN() {
		return userCRN;
	}

	public String getCorpCRN() {
	return corpCRN;
}

public void setCorpCRN(String corpCRN) {
	this.corpCRN = corpCRN;
}

	public void setUserCRN(String userCRN) {
		this.userCRN = userCRN;
	}

	

	public String getStatusCode() {
		return statusCode;
	}

	public void setStatusCode(String statusCode) {
		this.statusCode = statusCode;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public List<Limit> getLimits() {
		return limits;
	}

	public void setLimits(List<Limit> limits) {
		this.limits = limits;
	}

@JacksonXmlElementWrapper(localName="limits")
@JacksonXmlProperty(localName="limits")
	
	public List<Limit> limits;
	
}

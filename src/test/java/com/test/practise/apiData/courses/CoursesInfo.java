package com.test.practise.apiData.courses;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonPropertyOrder({ "webAutomation", "api", "mobile" })
public class CoursesInfo {
	@JsonProperty("webAutomation")
	private List<WebAutomationInfo> webAutomation;

	@JsonProperty("api")
	private List<ApiInfo> api;

	@JsonProperty("mobile")
	private List<MobileInfo> mobile;

	// Getters and setters
	// ...

	public List<WebAutomationInfo> getWebAutomation() {
		return webAutomation;
	}

	public void setWebAutomation(List<WebAutomationInfo> webAutomation) {
		this.webAutomation = webAutomation;
	}

	public List<ApiInfo> getApi() {
		return api;
	}

	public void setApi(List<ApiInfo> api) {
		this.api = api;
	}

	public List<MobileInfo> getMobile() {
		return mobile;
	}

	public void setMobile(List<MobileInfo> mobile) {
		this.mobile = mobile;
	}
}
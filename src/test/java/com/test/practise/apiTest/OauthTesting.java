package com.test.practise.apiTest;

import java.util.List;
import java.util.Map;

import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.test.utils.Message;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import com.test.practise.apiData.courses.GetAllCoursesInfo;
import com.test.practise.apiData.courses.WebAutomationInfo;

import static com.test.utils.YamlReader.*;

public class OauthTesting {

	@Test
	public void getAccessToken() throws JsonMappingException, JsonProcessingException {
		ObjectMapper jsonMappper = new ObjectMapper();
		Map<String, String> formData = getMapFromYaml.apply("formdata");
		String tokenResponse = RestAssured.given().formParams(formData).when()
				.post("https://rahulshettyacademy.com/oauthapi/oauth2/resourceOwner/token").then().extract().response()
				.asString();
		JsonPath res = new JsonPath(tokenResponse);
		String accessToken = res.getString("access_token");
		Message.log(accessToken);
		String courseResponse = RestAssured.given().queryParam("access_token", accessToken).when()
				.get("https://rahulshettyacademy.com/oauthapi/getCourseDetails").then().extract().response().asString();
		System.out.println(courseResponse);
		GetAllCoursesInfo coursesInfo = jsonMappper.readValue(courseResponse, GetAllCoursesInfo.class);
		List<WebAutomationInfo> webAutomationInfo = coursesInfo.getCourses().getWebAutomation();
		for(int i = 0; i<webAutomationInfo.size();i++) {
			System.out.println(webAutomationInfo.get(i).getCourseTitle()); 	
		}
	}
}

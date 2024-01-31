package com.test.practise.apiTest;

import java.util.ArrayList;
import java.util.List;

import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.test.practise.apiData.LocationInfo;
import com.test.practise.apiData.MapInfo;
import com.test.utils.Message;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class RestAssuredTest {
	Response response;

	RequestSpecification request;
	ObjectMapper JsonMapper;
	String placeID;

	@Test(priority = 1)
	public void init() {
		JsonMapper = new ObjectMapper();
		request = RestAssured.given();

	}

	@Test(priority = 2)
	public void addPlace() throws JsonProcessingException {
		List<String> types = new ArrayList<String>();

		types.add("Puma");
		types.add("Shop");

		MapInfo mapInfo = new MapInfo();
		LocationInfo location = new LocationInfo();
		location.setLat(901.01);
		location.setLng(701.84);

		mapInfo.setLocation(location);
		mapInfo.setTypes(types);
		mapInfo.setAccuracy(80);
		mapInfo.setName("Anurag");
		mapInfo.setPhoneNumber("+447819024461");
		mapInfo.setAddress("London - UK");
		mapInfo.setWebsite("wwww.testautomation.com/Anurag");
		mapInfo.setLanguage("English-Hindi");

		String postBody = JsonMapper.writerWithDefaultPrettyPrinter().writeValueAsString(mapInfo);

		response = request.contentType("application/json").queryParam("key", "qaclick123").body(postBody).when()
				.post("/maps/api/place/add/json").then().extract().response();

		JsonPath json = new JsonPath(response.asString());
		Assert.assertEquals(json.getString("status"), "OK");
		Message.pass("Verified Place Sucessful Submiited Message");
		Message.pass("Submitted the Place with place ID " + json.getString("place_id"));
		placeID = json.getString("place_id");
	}

	@Test(priority = 3)
	public void getPlace() throws JsonProcessingException {
		response = request.contentType("application/json").queryParam("key", "qaclick123")
				.queryParam("place_id", placeID).when().get("/maps/api/place/get/json").then().extract().response();
		JsonPath json = new JsonPath(response.asString());
		Assert.assertEquals(json.getString("name"), "Anurag");
		Message.pass("Verified Place is Added");
	}

	@Test(priority = 4)
	public void updatePlace() throws JsonProcessingException {
		JSONObject body = new JSONObject();
		body.put("place_id", placeID);
		body.put("address", "70 Summer walk, UK");
		body.put("key", "qaclick123");

		response = request.contentType("application/json").queryParam("key", "qaclick123").body(body.toString()).when()
				.put("/maps/api/place/update/json").then().extract().response();
		JsonPath json = new JsonPath(response.asString());
		Assert.assertEquals(json.getString("msg"), "Address successfully updated");
		Message.pass("Verified address is updated Response");
	}

	@Test(priority = 6)
	public void getPlaceUpdated() throws JsonProcessingException {
		response = request.contentType("application/json").queryParam("key", "qaclick123")
				.queryParam("place_id", placeID).when().get("/maps/api/place/get/json").then().extract().response();
		JsonPath json = new JsonPath(response.asString());
		Assert.assertEquals(json.getString("address"), "70 Summer walk, UK");
		Message.pass("Verified address is updated");
	}

	@Test(priority = 7)
	public void deletePlace() throws JsonProcessingException {
		JSONObject body = new JSONObject();
		body.put("place_id", placeID);
		response = request.contentType("application/json").queryParam("key", "qaclick123").body(body.toString()).when()
				.delete("/maps/api/place/delete/json").then().extract().response();
		JsonPath json = new JsonPath(response.asString());
		Assert.assertEquals(json.getString("status"), "OK");
		Message.pass("Verified Place Sucessful Deleted Message");
	}

}

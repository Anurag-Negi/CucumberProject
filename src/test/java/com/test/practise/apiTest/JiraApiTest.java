package com.test.practise.apiTest;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

import org.json.JSONTokener;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.json.JSONObject;

import com.test.utils.ConfigPropertyReader;
import com.test.utils.Message;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class JiraApiTest {
	private String username, password;
	private String jsonFilesPath;
	String createdJiraId, addedCommentId;

	@BeforeTest
	public void init() {
		RestAssured.baseURI = "https://anuragnegiwork.atlassian.net";
		username = ConfigPropertyReader.getProperty("usernameJira");
		password = ConfigPropertyReader.getProperty("passwordJira");
		String currentDirectory = System.getProperty("user.dir");

		jsonFilesPath = currentDirectory + File.separator + "src" + File.separator + "test" + File.separator
				+ "resources" + File.separator + "testdata" + File.separator + "JiraAPI" + File.separator;

	}

	@Test(priority = 1)
	public void createIssue() throws IOException {
		JSONTokener jsonTokener = new JSONTokener(new FileReader(jsonFilesPath + "createIssue.json"));
		JSONObject body = new JSONObject(jsonTokener);

		if (body.has("fields")) {
			JSONObject fields = body.getJSONObject("fields");
			if (fields.has("summary")) {
				fields.put("summary", "Created The Bug Through Automation Test Using RestAssured");
			}
			if (fields.has("description")) {
				fields.put("description", "RestAssured Automation");
			}
		}

		RequestSpecification request = RestAssured.given().auth().preemptive().basic(username, password);
		Response response = request.contentType("application/json").body(body.toString()).when()
				.post("/rest/api/2/issue").then().extract().response();

		Assert.assertEquals(response.getStatusCode(), 201);
		Message.log((response.asString()));
		JSONObject result = new JSONObject(response.asString());
		createdJiraId = result.getString("id");
		Message.log(result.getString("id"));
		Message.log(result.getString("key"));
		Message.log(result.getString("self"));
	}

	@Test(priority = 2)
	public void addComment() throws FileNotFoundException {
		JSONTokener jsonTokener = new JSONTokener(new FileReader(jsonFilesPath + "addComment.json"));
		JSONObject body = new JSONObject(jsonTokener);

		if (body.has("body")) {
			body.put("body", "First Comment Added Through RestAssured Automation");
		}

		RestAssured.given().auth().preemptive().basic(username, password).contentType("application/json")
				.pathParam("key", createdJiraId).body(body.toString()).when().post("/rest/api/2/issue/{key}/comment")
				.then().extract().response();

		if (body.has("body")) {
			body.put("body", "Second Comment Added Through RestAssured Automation");
		}

		RestAssured.given().auth().preemptive().basic(username, password).contentType("application/json")
				.pathParam("key", createdJiraId).body(body.toString()).when().post("/rest/api/2/issue/{key}/comment")
				.then().extract().response();

		if (body.has("body")) {
			body.put("body", "Third Comment Added Through RestAssured Automation");
		}

		RequestSpecification request = RestAssured.given().auth().preemptive().basic(username, password);
		Response response = request.contentType("application/json").pathParam("key", createdJiraId)
				.body(body.toString()).when().post("/rest/api/2/issue/{key}/comment").then().extract().response();

		Assert.assertEquals(response.getStatusCode(), 201);
		JSONObject result = new JSONObject(response.asString());
		addedCommentId = result.getString("id");

	}

	@Test(priority = 3)
	public void updateComment() throws FileNotFoundException {
		JSONTokener jsonTokener = new JSONTokener(new FileReader(jsonFilesPath + "addComment.json"));
		JSONObject body = new JSONObject(jsonTokener);
		if (body.has("body")) {
			body.put("body", "Updated Comment Added Through RestAssured Automation");
		}

		RequestSpecification request = RestAssured.given().auth().preemptive().basic(username, password);
		Response response = request.contentType("application/json").pathParam("jiraKey", createdJiraId)
				.pathParam("commentKey", addedCommentId).body(body.toString()).when()
				.put("/rest/api/2/issue/{jiraKey}/comment/{commentKey}").then().extract().response();

		Assert.assertEquals(response.getStatusCode(), 200);
	}

	@Test(priority = 4)
	public void addAttachment() throws FileNotFoundException {
		RequestSpecification request = RestAssured.given().auth().preemptive().basic(username, password);
		Response response = request.header("X-Atlassian-Token", "no-check")
				.multiPart(new File(jsonFilesPath + "/attachment.txt")).contentType("multipart/form-data")
				.pathParam("jiraKey", createdJiraId).when().post("/rest/api/2/issue/{jiraKey}/attachments").then()
				.extract().response();
		Assert.assertEquals(response.getStatusCode(), 200);
	}

	@Test(priority = 5)
	public void getIssueInfo() throws FileNotFoundException {
		String comment = null;
		RequestSpecification request = RestAssured.given().auth().preemptive().basic(username, password);
		Response response = request.contentType("application/json").pathParam("jiraKey", createdJiraId)
				.queryParam("fields", "comment").get("/rest/api/2/issue/{jiraKey}").then().extract().response();
		JsonPath js = new JsonPath(response.asString());

		int size = js.getInt("fields.comment.comments.size()");
		System.out.println(size);
		for (int i = 0; i < size; i++) {
			String commentId = js.get("fields.comment.comments[" + i + "].id").toString();
			System.out.println(commentId);

			if (commentId.equalsIgnoreCase(addedCommentId)) {
				comment = js.get("fields.comment.comments[" + i + "].body");
			} else {
				comment = "Not working";
			}
		}
		Assert.assertEquals(response.getStatusCode(), 200);
		Assert.assertEquals(comment, "Updated Comment Added Through RestAssured Automation");
	}

	@Test(priority = 6)
	public void deleteIssue() {
		RequestSpecification request = RestAssured.given().auth().preemptive().basic(username, password);
		Response response = request.contentType("application/json").pathParam("key", createdJiraId).when()
				.delete("/rest/api/2/issue/{key}").then().extract().response();

		Assert.assertEquals(response.getStatusCode(), 204);
	}
}

package com.test.practise.apiTest;

import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.test.utils.Message;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class LibraryAPITest {

	@BeforeTest
	public void init() {
		RestAssured.baseURI = "http://216.10.245.166";
	}

	@DataProvider(name = "GetBooksInfo")
	public Object[][] getBooksInfo() {
		return new Object[][] { { "Cucumber", "C11", "71123", "Mandeep" }, { "Cypress", "A11", "71123", "Pooja" },
				{ "RestAssured", "B11", "71123", "Anurag Negi" }, { "MicoServices", "B12", "71123", "Anurag Negi" } };
	}

	@Test(priority = 1, dataProvider = "GetBooksInfo")
	public void addBooks(String name, String isbn, String aisle, String author) {
		RequestSpecification request = RestAssured.given();
		JSONObject body = new JSONObject();
		body.put("name", name);
		body.put("isbn", isbn);
		body.put("aisle", aisle);
		body.put("author", author);

		Response response = request.contentType("application/json").body(body.toString()).when()
				.post("Library/Addbook.php").then().extract().response();
		JsonPath res = new JsonPath(response.asString());
		Assert.assertEquals(res.getString("Msg"), "successfully added");
		Assert.assertEquals(res.getString("ID"), body.get("isbn").toString() + body.get("aisle").toString());
	}

	@Test(priority = 2)
	public void getBookDetailsByAuthorName() {
		RequestSpecification request = RestAssured.given();
		Response response = request.contentType("application/json").queryParam("AuthorName", "Anurag Negi").when()
				.get("/Library/GetBook.php").then().extract().response();
		JsonPath res = new JsonPath(response.asString());
		Message.log(res.toString());
		Assert.assertEquals(res.getString("[0].book_name"), "RestAssured");
		Assert.assertEquals(res.getString("[1].book_name"), "MicoServices");
	}

	@Test(priority = 3)
	public void getBookDetailsByID() {
		RequestSpecification request = RestAssured.given();
		Message.log("**********************");
		Response response = request.contentType("application/json").queryParam("ID", "B1271123").when()
				.get("/Library/GetBook.php").then().log().all().extract().response();
		System.out.println(response);
		JsonPath res = new JsonPath(response.asString());
		Assert.assertEquals(res.getString("[0].book_name"), "MicoServices");
	}

	@Test(priority = 4, dataProvider = "GetBooksInfo")
	public void deleteBooks(String name, String isbn, String aisle, String author) {
		RequestSpecification request = RestAssured.given();
		JSONObject body = new JSONObject();
		body.put("ID", isbn + aisle);

		Response response = request.contentType("application/json").body(body.toString()).when()
				.post("/Library/DeleteBook.php").then().extract().response();
		JsonPath res = new JsonPath(response.asString());
		Assert.assertEquals(res.getString("msg"), "book is successfully deleted");
	}

	// NOTES
	/*
	 * public void testStaticPayloadFromFiles() throws IOException { String dataBody
	 * = new String(Files.readAllBytes(Paths.get("PATH OF THE JSON FILE"))); }
	 * 
	 * 
	 */
	/*
	 * String inputFile = "path/to/your/input.json"; JSONTokener jsonTokener = new
	 * JSONTokener(new FileReader(inputFile)); JSONObject jsonObject = new
	 * JSONObject(jsonTokener);
	 */

}

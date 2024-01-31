package com.test.practise.apiTest;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.test.practise.apiData.TestPayload;
import com.test.utils.Message;

import io.restassured.path.json.JsonPath;

public class MockJsonTest {

//	1. Print No of courses returned by API
//
//	2.Print Purchase Amount
//
//	3. Print Title of the first course
//
//	4. Print All course titles and their respective Prices
//
//	5. Print no of copies sold by RPA Course
//
//	6. Verify if Sum of all Course prices matches with Purchase Amount

	@Test
	public void testJsonData() {
		int sum = 0;
		JsonPath json = new JsonPath(TestPayload.coursePriceJson());
		int count = json.getInt("courses.size()");
		Message.log("Total Number of courses is : " + json.getInt("courses.size()"));
		Message.log("Purchase Amount is : " + json.getInt("dashboard.purchaseAmount"));
		Message.log("Title of the first courses : " + json.getString("courses[0].title"));
		for (int i = 0; i < count; i++) {
			Message.log(json.getString("courses[" + i + "].title"));
		}
		for (int i = 0; i < count; i++) {
			if ((json.getString("courses[" + i + "].title")).equals("RPA"))
				Message.log("Number of RPA copies sold : " + json.getInt("courses[" + i + "].copies"));
		}
		for (int i = 0; i < count; i++) {
			sum += json.getInt("courses[" + i + "].price") * json.getInt("courses[" + i + "].copies");
		}
		Assert.assertEquals(sum, json.getInt("dashboard.purchaseAmount"));
		Message.pass("Verifyied if Sum of all Course prices matches with Purchase Amount");
	}

}

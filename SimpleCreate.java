package com.omrbranch.RestAssured;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class SimpleCreate {
	public static void main(String[] args) {
		SimpleCreate simple = new SimpleCreate();
		simple.createFlight();
		simple.updateFlight();
	}

	RequestSpecification reqspec;

	public void createFlight() {
		RequestSpecification reqspec;
		// 1. initilize the rest assured class
		reqspec = RestAssured.given();
		// 2. Header, payload/requestBody,Auth
		
		RequestSpecification head = reqspec.header("content-Type", "application/json");
		
		
		
		
		// 2.1 pass payload
		RequestSpecification body = head.body("\"{\\r\\n\" + \"    \\\"flightName\\\": \\\"AirIndia\\\",\\r\\n\" + \"    \\\"Country\\\": \\\"India\\\",\\r\\n\"\r\n"
				+ "				+ \"    \\\"Destinations\\\": \\\"87\\\",\\r\\n\"\r\n"
				+ "				+ \"    \\\"URL\\\": \\\"https:\\\\/\\\\/en.wikipedia.org\\\\/wiki\\\\/Air_India\\\"\\r\\n\" + \"}");

		reqspec = reqspec.body("{\r\n" + "    \"flightName\": \"AirIndia\",\r\n" + "    \"Country\": \"India\",\r\n"
				+ "    \"Destinations\": \"87\",\r\n"
				+ "    \"URL\": \"https:\\/\\/en.wikipedia.org\\/wiki\\/Air_India\"\r\n" + "}");
		
			Response post = body.post("https://www.omrbranch.com/api/flights");
			

		// 3. reqType , endpoint

		 Response response = reqspec.post("https://www.omrbranch.com/api/flights");
		 

		// status code

		int statusCode = post.getStatusCode();
		System.out.println(statusCode);

		String asString = response.asString();
		System.out.println(asString);

		String asPrettyString = response.asPrettyString();
		System.out.println(asPrettyString);

		// update a flight
	}

	public void updateFlight() {
		RequestSpecification reqspe1;
		reqspe1 = RestAssured.given();
		reqspe1.header("content-Type", "application/json");

		Response put = reqspe1.get("https://www.omrbranch.com/api/flight/55172");

		int statusCode = put.getStatusCode();
		System.out.println(statusCode);

		String asString = put.asString();
		System.out.println(asString);

		String asPrettyString = put.asPrettyString();
		System.out.println(asPrettyString);
	}

	// update a particular data in flight

	public void updateFlight1() {
		RequestSpecification given;
		given = RestAssured.given();
		given = given.header("Content-Type", "application/json");

		given = given.body("{\r\n" + "    \"Destinations\": 60\r\n" + "}");
		Response patch = given.patch("https://www.omrbranch.com/api/flight/55151");

		int statusCode = patch.getStatusCode();
		System.out.println(statusCode);

		String asString = patch.asString();
		System.out.println(asString);

		String asPrettyString = patch.asPrettyString();
		System.out.println(asPrettyString);

	}

}

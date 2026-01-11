package com.omrbranch.RestAssured;

import com.omrbranch.baseclass.BaseClass;

import io.restassured.response.Response;

public class Login extends BaseClass {
public void get() {
initRestAssured();
addHeader("accept", "applicaton/json");
addBasicAuth("sarfuddinkhan48914@gmail.com","Sarfu@2001");
Response response = getResponse("POST","https://www.omrbranch.com/api/postmanBasicAuthLogin");
printResponse(response);
}
public static void main(String[] args) {
	Login login = new Login();
	login.get();
}


}
package com.epam;

import io.restassured.RestAssured;
import org.testng.annotations.Test;

public class UserApiTest {

    @Test
    public void getUsers() {

        RestAssured
                .given()
                .when()
                .get("https://reqres.in/api/users?page=2")
                .then()
                .statusCode(200);
    }
}

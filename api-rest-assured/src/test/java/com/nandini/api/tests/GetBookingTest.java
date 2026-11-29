
package com.nandini.api.tests;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class GetBookingTest {

    @Test
    public void getBookingTest() {

        given()
            .pathParam("id", 5)

        .when()
            .get("https://restful-booker.herokuapp.com/booking/{id}")

        .then()
            .statusCode(200)
            .contentType("application/json")
            .body("firstname", notNullValue())
            .body("lastname", notNullValue());

    }
}

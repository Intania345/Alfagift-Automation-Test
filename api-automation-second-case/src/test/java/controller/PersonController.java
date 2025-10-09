package controller;

import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class PersonController {
    private final String BASE_URL = "https://fakerapi.it";

    public Response getPersonsData() {
        return given()
                .baseUri(BASE_URL)
                .basePath("/api/v2/persons")
                .queryParam("_quantity", 10)
                .queryParam("_gender", "male")
                .queryParam("_birthday_start", "1990-01-01")
                .queryParam("_birthday_end", "2000-12-31")
                .when()
                .get()
                .then()
                .extract().response();
    }
}

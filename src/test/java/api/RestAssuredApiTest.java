package api;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.greaterThan;
import static org.hamcrest.Matchers.lessThan;

public class RestAssuredApiTest {

    @Test
    public void getJsonPlaceholderPostShouldReturnExpectedContent() {
        Response response = given()
                .accept(ContentType.JSON)
                .when()
                .get("https://jsonplaceholder.typicode.com/posts/1")
                .then()
                .statusCode(200)
                .time(lessThan(5000L))
                .extract().response();

        response.then().body("userId", equalTo(1));
        response.then().body("id", equalTo(1));
        response.then().body("title", equalTo("sunt aut facere repellat provident occaecati excepturi optio reprehenderit"));
    }

    @Test
    public void createJsonPlaceholderPostShouldReturnCreatedResource() {
        String payload = "{\"title\":\"i2i test\",\"body\":\"automation demo\",\"userId\":1}";

        Response response = given()
                .contentType(ContentType.JSON)
                .body(payload)
                .when()
                .post("https://jsonplaceholder.typicode.com/posts")
                .then()
                .statusCode(201)
                .time(lessThan(5000L))
                .extract().response();

        response.then().body("title", equalTo("i2i test"));
        response.then().body("body", equalTo("automation demo"));
        response.then().body("userId", equalTo(1));
    }
}

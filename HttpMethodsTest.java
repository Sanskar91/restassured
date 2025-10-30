package tests;

import io.restassured.http.ContentType;
import org.testng.annotations.Test;
import testbase.BaseTest;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class HttpMethodsTest extends BaseTest {

    @Test
    public void getUsers() {
        given()
                .when().get("/users")
                .then().statusCode(200)
                .body("size()", greaterThan(0))
                .body("[0].id", notNullValue());
    }

    @Test
    public void createUser_POST() {
        String payload = "{ \"title\":\"morpheus\", \"body\":\"leader\", \"userId\": 1 }";
        given().contentType(ContentType.JSON).body(payload)
                .when().post("/posts")
                .then().statusCode(201)
                .body("id", notNullValue());
    }

    @Test
    public void updateUser_PUT() {
        String payload = "{ \"id\":1, \"title\":\"neo\", \"body\":\"chosen\", \"userId\":1 }";
        given().contentType(ContentType.JSON).body(payload)
                .when().put("/posts/1")
                .then().statusCode(200)
                .body("title", equalTo("neo"));
    }

    @Test
    public void deleteUser_DELETE() {
        given()
                .when().delete("/posts/1")
                .then().statusCode(anyOf(is(200), is(204)));
    }
}

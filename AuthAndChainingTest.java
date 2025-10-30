package tests;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.annotations.Test;
import testbase.BaseTest;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class AuthAndChainingTest extends BaseTest {

    @Test
    public void apiChaining() {
        // Create
        Response create =
                given().contentType(ContentType.JSON)
                        .body("{\"title\":\"chain\",\"body\":\"demo\",\"userId\":1}")
                        .when().post("/posts")
                        .then().statusCode(201)
                        .extract().response();

        int id = create.jsonPath().getInt("id");

        // Use the id (dummy GET)
        when().get("/posts/" + id).then()
                .statusCode(anyOf(is(200), is(404))); // JSONPlaceholder may not persist

        // Delete (typically returns 200)
        when().delete("/posts/" + id)
                .then().statusCode(anyOf(is(200), is(204)));
    }

    @Test
    public void basicAuth_httpbin() {
        given().baseUri("https://httpbin.org")
                .auth().preemptive().basic("user","passwd")
                .when().get("/basic-auth/user/passwd")
                .then().statusCode(200).body("authenticated", equalTo(true));
    }

    @Test
    public void bearerToken_httpbin() {
        given().baseUri("https://httpbin.org")
                .auth().oauth2("demo-token")
                .when().get("/bearer")
                .then().statusCode(200).body("authenticated", equalTo(true));
    }
}

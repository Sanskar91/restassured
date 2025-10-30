package tests;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class ParamsHeadersCookiesTest {

    @Test
    public void queryParams() {
        given()
                .baseUri("https://httpbin.org")
                .queryParam("page", 2)
                .queryParam("limit", 10)
                .when()
                .get("/get")          // <-- was a 404 path; httpbin echoes params on /get
                .then()
                .statusCode(200)
                .body("args.page", equalTo("2"))
                .body("args.limit", equalTo("10"));
    }
}

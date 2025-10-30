package tests;

import io.restassured.http.ContentType;
import models.PostCreate;
import org.testng.annotations.Test;
import testbase.BaseTest;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class PayloadPojoTest extends BaseTest {
    @Test
    public void createWithPojo() {
        PostCreate p = new PostCreate("smith","agent",1);
        given().contentType(ContentType.JSON).body(p)
                .when().post("/posts")
                .then().statusCode(201)
                .body("title", equalTo("smith"))
                .body("id", notNullValue());
    }
}

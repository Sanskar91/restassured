package tests;

import org.testng.annotations.Test;
import testbase.BaseTest;
import static io.restassured.RestAssured.*;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;

public class SchemaValidationTest extends BaseTest {
    @Test
    public void validateJsonSchema() {
        when().get("/users")
                .then().statusCode(200)
                .body(matchesJsonSchemaInClasspath("schemas/user_list_schema.json"));
    }
}

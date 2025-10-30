package testbase;

import io.restassured.RestAssured;
import org.testng.annotations.BeforeClass;

public class BaseTest {
    @BeforeClass
    public void setup() {
        // Public, no-auth fake API
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
    }
}

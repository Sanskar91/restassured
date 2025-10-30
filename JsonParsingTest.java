package tests;

import io.restassured.path.json.JsonPath;
import org.testng.annotations.Test;
import testbase.BaseTest;
import static io.restassured.RestAssured.*;

public class JsonParsingTest extends BaseTest {
    @Test
    public void parseJson() {
        String json =
                when().get("/posts?userId=1")
                        .then().statusCode(200)
                        .extract().asString();

        JsonPath jp = new JsonPath(json);
        assert jp.getList("$").size() > 0;
        assert jp.getString("[0].title") != null;
    }
}

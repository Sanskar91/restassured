package tests;

import io.restassured.http.ContentType;
import models.PostCreate;
import models.PostResp;
import org.testng.annotations.Test;
import testbase.BaseTest;
import static io.restassured.RestAssured.*;

public class SerDeTest extends BaseTest {
    @Test
    public void serializeDeserialize() {
        PostCreate req = new PostCreate("oracle","architect",1);
        PostResp resp =
                given().contentType(ContentType.JSON).body(req)
                        .when().post("/posts")
                        .then().statusCode(201)
                        .extract().as(PostResp.class);

        assert resp.id > 0;
        assert "oracle".equals(resp.title);
    }
}

package tests;

import org.testng.annotations.Test;
import java.io.File;
import java.nio.file.*;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class FileUploadDownloadTest {
    @Test
    public void uploadMultipart() throws Exception {
        File file = new File(getClass().getClassLoader().getResource("sample.txt").toURI());
        given().baseUri("https://httpbin.org")
                .multiPart("file", file)
                .multiPart("meta", "test upload")
                .when().post("/post")
                .then().statusCode(200).body("files.file", notNullValue());
    }

    @Test
    public void downloadFile() throws Exception {
        byte[] bytes =
                given().baseUri("https://httpbin.org")
                        .when().get("/image/png")
                        .then().statusCode(200).extract().asByteArray();

        Path out = Paths.get("target/downloads/logo.png");
        Files.createDirectories(out.getParent());
        Files.write(out, bytes);
        assert Files.size(out) > 0;
    }
}

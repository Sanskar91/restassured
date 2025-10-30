package tests;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import io.restassured.http.ContentType;
import io.restassured.path.xml.XmlPath;

public class XmlParsingTest {

    @Test
    public void parseSoapXml() {
        String envelope = """
          <soap:Envelope xmlns:soap="http://schemas.xmlsoap.org/soap/envelope/"
                          xmlns:tem="http://tempuri.org/">
            <soap:Header/>
            <soap:Body>
              <tem:Add>
                <tem:intA>10</tem:intA>
                <tem:intB>5</tem:intB>
              </tem:Add>
            </soap:Body>
          </soap:Envelope>
        """;

        String resp =
                given().baseUri("http://www.dneonline.com")
                        .basePath("/calculator.asmx")
                        .contentType("text/xml; charset=utf-8")
                        .header("SOAPAction","http://tempuri.org/Add")
                        .body(envelope)
                        .when().post()
                        .then().statusCode(200)
                        .extract().asString();

        XmlPath xp = new XmlPath(resp);
        int result = xp.getInt("Envelope.Body.AddResponse.AddResult");
        assert result == 15;
    }
}

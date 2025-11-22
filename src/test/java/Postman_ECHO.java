import org.apache.http.HttpStatus;
import org.junit.jupiter.api.*;
import java.util.HashMap;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

@TestClassOrder(ClassOrderer.OrderAnnotation.class)
public class Postman_ECHO {

    @Test
    @Order(1)
    public void GETRequest() {

        given()
                .baseUri("https://postman-echo.com")
                .when()
                .get("/get?foo1=bar1&foo2=bar2")
                .then()
                .assertThat()
                .statusCode(HttpStatus.SC_OK)
                .log()
                .all();
    }

    @Test
    @Order(2)
    public void POSTRawText() {
        HashMap<String, String> rawtext = new HashMap<>();
        rawtext.put("This is expected to be sent back as part of response body.", "true");
        given()
                .baseUri("https://postman-echo.com/post")
                .body(rawtext)
                .when()
                .post()
                .then()
                .log()
                .all()
                .and()
                .statusCode(HttpStatus.SC_OK)
                .body("data", equalTo("{\"This is expected to be sent back as part of response body.\":\"true\"}"));
    }

    @Test
    @Order(2)
    public void POSTFormData() {

        given()
                .baseUri("https://postman-echo.com")
                .contentType("multipart/form-data; charset=utf-8")
                .multiPart("foo1", "bar1")
                .multiPart("foo2", "bar2")
                .when()
                .post("/post")
                .then()
                .log()
                .body()
                .and()
                .statusCode(HttpStatus.SC_OK);

    }

    @Test
    @Order(3)
    public void PUTRequest() {

        given()
                .baseUri("https://postman-echo.com").body("This is expected to be sent back as part of response body.")
                .when()
                .put("/put")
                .then()
                .log()
                .body()
                .and()
                .statusCode(HttpStatus.SC_OK)
                .body("data", equalTo("This is expected to be sent back as part of response body."));
    }

    @Test
    @Order(4)
    public void PATCHRequest() {

        given()
                .baseUri("https://postman-echo.com").body("This is expected to be sent back as part of response body.")
                .when()
                .patch("/patch")
                .then()
                .log()
                .body()
                .and()
                .statusCode(HttpStatus.SC_OK)
                .body("data", equalTo("This is expected to be sent back as part of response body."));
    }

    @Test
    @Order(5)
    public void DELETERequest() {

        given()
                .baseUri("https://postman-echo.com/delete").body("This is expected to be sent back as part of response body.")
                .when()
                .delete("data")
                .then()
                .log()
                .all()
                .and()
                .statusCode(HttpStatus.SC_NOT_FOUND);
    }
}

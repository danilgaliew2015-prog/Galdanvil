package lesson_8;

import org.junit.jupiter.api.Test;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class PostmanEchoTest {

    // 1. GET
    @Test
    public void testGetRequest() {
        given()
                .baseUri("https://postman-echo.com")
                .when()
                .get("/get?foo1=bar1&foo2=bar2")
                .then()
                .statusCode(200)
                .body("args.foo1", equalTo("bar1"))
                .body("args.foo2", equalTo("bar2"));
    }

    // 2. POST Raw Text
    @Test
    public void testPostRawText() {
        given()
                .baseUri("https://postman-echo.com")
                .contentType("text/plain")
                .body("This is expected to be sent back as part of response body.")
                .when()
                .post("/post")
                .then()
                .statusCode(200)
                .body("data", equalTo("This is expected to be sent back as part of response body."));
    }

    // 3. POST Form Data
    @Test
    public void testPostFormData() {
        given()
                .baseUri("https://postman-echo.com")
                .contentType("application/x-www-form-urlencoded; charset=UTF-8")
                .formParam("foo1", "bar1")
                .formParam("foo2", "bar2")
                .when()
                .post("/post")
                .then()
                .statusCode(200)
                .body("form.foo1", equalTo("bar1"))
                .body("form.foo2", equalTo("bar2"));
    }

    // 4. PUT
    @Test
    public void testPutRequest() {
        given()
                .baseUri("https://postman-echo.com")
                .contentType("application/json")
                .body("{\"name\": \"updated\"}")
                .when()
                .put("/put")
                .then()
                .statusCode(200)
                .body("json.name", equalTo("updated"));
    }

    // 5. PATCH
    @Test
    public void testPatchRequest() {
        given()
                .baseUri("https://postman-echo.com")
                .contentType("application/json")
                .body("{\"name\": \"patched\"}")
                .when()
                .patch("/patch")
                .then()
                .statusCode(200)
                .body("json.name", equalTo("patched"));
    }

    // 6. DELETE
    @Test
    public void testDeleteRequest() {
        given()
                .baseUri("https://postman-echo.com")
                .when()
                .delete("/delete")
                .then()
                .statusCode(200);
    }
}
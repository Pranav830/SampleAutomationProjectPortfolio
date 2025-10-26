package apiTests;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.Map;

public class CreateUserTest {

    @Test
    public void verifyCreateUser() {
        Map<String, Object> body = new HashMap<>();
        body.put("email", "testuser" + System.currentTimeMillis() + "@example.com");
        body.put("username", "testuser");
        body.put("password", "Password123");

        Response res = RestAssured
                .given()
                .contentType(ContentType.JSON)
                .body(body)
                .post("https://jsonplaceholder.typicode.com/users");

        Assert.assertTrue(res.statusCode() == 201 || res.statusCode() == 200);
    }
}

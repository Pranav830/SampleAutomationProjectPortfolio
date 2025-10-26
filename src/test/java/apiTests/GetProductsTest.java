package apiTests;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class GetProductsTest {

    @Test
    public void verifyGetProducts() {
        Response res = RestAssured.get("https://fakestoreapi.com/products");
        Assert.assertEquals(res.statusCode(), 200);
        Assert.assertTrue(res.jsonPath().getList("$").size() > 0);
    }
}

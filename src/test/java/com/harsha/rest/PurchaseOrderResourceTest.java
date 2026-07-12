package com.harsha.rest;

import io.quarkus.test.junit.QuarkusTest;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.is;

@QuarkusTest
class PurchaseOrderResourceTest {
    @Test
    void testHelloEndpoint() {
        given()
          .when().get("/purchase-orders")
          .then()
             .statusCode(200)
             .body(is("Hello from Quarkus REST"));
    }

}
package validators;

import steps.RateSteps;
import static io.restassured.RestAssured.given;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.hasKey;

public class RateValidator {

    public void validateSchema(int statusCode, String currency) {
        given()
                .log().all()
                .when()
                .get(RateSteps.BASE_URL + currency + RateSteps.TAILS)
                .then().log().all()
                .body(matchesJsonSchemaInClasspath("schemas/rate_schema.json"))
                .statusCode(statusCode);
    }

    public void validateHeadersSchema(String currency) {
        given()
                .log().all()
                .when()
                .get(RateSteps.BASE_URL + currency + RateSteps.TAILS)
                .then().log().all()
                .statusCode(200)
                .header("Content-Type", containsString("application/json"));
    }

    public void validateKeys(String currency) {
        given()
                .log().all()
                .when()
                .get(RateSteps.BASE_URL + currency + RateSteps.TAILS)
                .then().log().all()
                .statusCode(200)
                .body("$", hasKey("amount"))
                .body("$", hasKey("grow"))
                .body("$", hasKey("scale"));
    }

}
package steps;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.hasKey;

public class RateSteps {
    public static final String BASE_URL = "https://kurs.onliner.by/sdapi/kurs/api/bestrate?currency=";
    public static final String TAILS = "&type=nbrb";

    public String getResponse(String currency) {
        return given()
                .log().all()
                .when()
                .get(BASE_URL + currency + TAILS)
                .then().log().all()
                .statusCode(200)
                .header("Content-Type", containsString("application/json"))
                .body("$", hasKey("amount"))
                .body("$", hasKey("grow"))
                .body("$", hasKey("scale"))
                .extract().asString();
    }

}
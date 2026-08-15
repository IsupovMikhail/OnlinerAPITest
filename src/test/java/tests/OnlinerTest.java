package tests;

import enums.Currency;
import steps.RateSteps;
import validators.RateValidator;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class OnlinerTest {

    private final RateSteps steps = new RateSteps();
    private final RateValidator validator = new RateValidator();

    @DataProvider(name = "currencies")
    public Object[][] currencyProvider() {
        return new Object[][]{
                {Currency.USD.getCode()},
                {Currency.EUR.getCode()},
                {Currency.RUB.getCode()}
        };
    }

    @Test(dataProvider = "currencies")
    public void checkRates(String currency) {
        String response = steps.getResponse(currency);
        validator.validateSchema(200, currency);
        validator.validateHeadersSchema(currency);
        validator.validateKeys(currency);
    }

}
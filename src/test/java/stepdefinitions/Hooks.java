package stepdefinitions;

import io.cucumber.java.*;
import utils.DriverFactory;

public class Hooks {

    @Before
    public void setUp() {
        DriverFactory.getDriver();
    }

    @After
    public void tearDown() {
        DriverFactory.closeDriver();
    }
}

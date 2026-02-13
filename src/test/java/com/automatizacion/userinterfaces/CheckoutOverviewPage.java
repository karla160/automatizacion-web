package com.automatizacion.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class CheckoutOverviewPage {
    public static final Target FINISH_BUTTON = Target.the("finish")
            .located(By.id("finish"));

    public static final Target COMPLETE_HEADER = Target.the("mensaje de confirmacion")
            .located(By.className("complete-header"));
}

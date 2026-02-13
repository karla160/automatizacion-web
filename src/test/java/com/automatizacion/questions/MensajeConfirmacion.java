package com.automatizacion.questions;

import com.automatizacion.userinterfaces.CheckoutOverviewPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

public class MensajeConfirmacion implements Question<String> {

    public static MensajeConfirmacion texto() {
        return new MensajeConfirmacion();
    }

    @Override
    public String answeredBy(Actor actor) {
        return CheckoutOverviewPage.COMPLETE_HEADER.resolveFor(actor).getText();
    }
}

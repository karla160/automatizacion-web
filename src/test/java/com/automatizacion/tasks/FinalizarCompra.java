package com.automatizacion.tasks;

import com.automatizacion.userinterfaces.CheckoutOverviewPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;

public class FinalizarCompra implements Task {

    public static FinalizarCompra ahora() {
        return new FinalizarCompra();
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(Click.on(CheckoutOverviewPage.FINISH_BUTTON));
    }
}

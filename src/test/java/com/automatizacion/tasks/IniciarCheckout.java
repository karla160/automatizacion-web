package com.automatizacion.tasks;

import com.automatizacion.userinterfaces.CartPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;

public class IniciarCheckout implements Task {

    public static IniciarCheckout desdeElCarrito() {
        return new IniciarCheckout();
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(CartPage.CHECKOUT_BUTTON, isClickable()).forNoMoreThan(10).seconds(),
                Click.on(CartPage.CHECKOUT_BUTTON)
        );
    }
}

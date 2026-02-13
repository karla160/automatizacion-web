package com.automatizacion.tasks;

import com.automatizacion.userinterfaces.ProductsPage;
import com.automatizacion.userinterfaces.CartPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class VerCarrito implements Task {

    public static VerCarrito ahora() {
        return new VerCarrito();
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(ProductsPage.CART_ICON),
                // espera hasta 10s a que el botón checkout esté visible en la página del carrito
                WaitUntil.the(CartPage.CHECKOUT_BUTTON, isVisible()).forNoMoreThan(10).seconds()
        );
    }
}

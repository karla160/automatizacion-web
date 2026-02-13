package com.automatizacion.tasks;

import com.automatizacion.userinterfaces.ProductsPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;

public class AgregarProductosAlCarrito implements Task {

    public static AgregarProductosAlCarrito dosProductos() {
        return new AgregarProductosAlCarrito();
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(ProductsPage.ADD_BACKPACK),
                Click.on(ProductsPage.ADD_BIKE_LIGHT)
        );
    }
}

package com.automatizacion.tasks;

import com.automatizacion.userinterfaces.CheckoutInfoPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class CompletarFormularioCompra implements Task {

    private final String nombre;
    private final String apellido;
    private final String postal;

    public CompletarFormularioCompra(String nombre, String apellido, String postal) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.postal = postal;
    }

    public static CompletarFormularioCompra conDatos(String nombre, String apellido, String postal) {
        return new CompletarFormularioCompra(nombre, apellido, postal);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                // Espera a que el campo FIRST_NAME sea visible (hasta 10 segundos)
                WaitUntil.the(CheckoutInfoPage.FIRST_NAME, isVisible()).forNoMoreThan(10).seconds(),

                Enter.theValue(nombre).into(CheckoutInfoPage.FIRST_NAME),
                Enter.theValue(apellido).into(CheckoutInfoPage.LAST_NAME),
                Enter.theValue(postal).into(CheckoutInfoPage.POSTAL_CODE),

                Click.on(CheckoutInfoPage.CONTINUE_BUTTON)
        );
    }
}

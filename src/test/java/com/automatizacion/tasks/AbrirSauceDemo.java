package com.automatizacion.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Open;

public class AbrirSauceDemo implements Task {

    public static AbrirSauceDemo enElNavegador() {
        return new AbrirSauceDemo();
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(Open.url("https://www.saucedemo.com/"));
    }
}

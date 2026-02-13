package com.automatizacion.tasks;

import com.automatizacion.userinterfaces.LoginPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;

public class Autenticarse implements Task {

    private final String user;
    private final String pass;

    public Autenticarse(String user, String pass) {
        this.user = user;
        this.pass = pass;
    }

    public static Autenticarse con(String user, String pass) {
        return new Autenticarse(user, pass);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Enter.theValue(user).into(LoginPage.USERNAME),
                Enter.theValue(pass).into(LoginPage.PASSWORD),
                Click.on(LoginPage.LOGIN_BUTTON)
        );
    }
}

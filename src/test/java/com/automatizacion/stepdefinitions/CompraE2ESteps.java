package com.automatizacion.stepdefinitions;

import com.automatizacion.questions.MensajeConfirmacion;
import com.automatizacion.tasks.*;
import io.cucumber.java.Before;
import io.cucumber.java.en.*;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.annotations.Managed;

import org.openqa.selenium.WebDriver;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;

public class CompraE2ESteps {

    private final Actor actor = Actor.named("Karla");

    @Managed(driver = "firefox")
    WebDriver driver;

    @Before
    public void setUp() {
        actor.can(BrowseTheWeb.with(driver));
    }

    @Given("que el usuario inicia sesion con credenciales validas")
    public void login() {
        actor.attemptsTo(
                AbrirSauceDemo.enElNavegador(),
                Autenticarse.con("standard_user", "secret_sauce")
        );
    }

    @When("agrega dos productos al carrito")
    public void agregaDosProductos() {
        actor.attemptsTo(AgregarProductosAlCarrito.dosProductos());
    }

    @When("visualiza el carrito")
    public void visualizaCarrito() {
        actor.attemptsTo(
                VerCarrito.ahora(),
                IniciarCheckout.desdeElCarrito()
        );
    }

    @When("completa el formulario de compra")
    public void completaFormulario() {
        actor.attemptsTo(
                CompletarFormularioCompra.conDatos("Karla", "Prueba", "15000")
        );
    }

    @When("finaliza la compra")
    public void finalizaCompra() {
        actor.attemptsTo(FinalizarCompra.ahora());
    }

    @Then("deberia ver el mensaje {string}")
    public void validaMensaje(String esperado) {
        assertThat(actor.asksFor(MensajeConfirmacion.texto()), equalTo(esperado));
    }
}

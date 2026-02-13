package com.automatizacion.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class ProductsPage {
    public static final Target ADD_BACKPACK = Target.the("agregar Sauce Labs Backpack")
            .located(By.id("add-to-cart-sauce-labs-backpack"));

    public static final Target ADD_BIKE_LIGHT = Target.the("agregar Sauce Labs Bike Light")
            .located(By.id("add-to-cart-sauce-labs-bike-light"));

    // Selector mejorado: el link clickeable tiene esta clase
    public static final Target CART_ICON = Target.the("icono del carrito")
            .located(By.cssSelector(".shopping_cart_link"));
}

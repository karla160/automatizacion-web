@compra
Feature: Flujo de compra E2E en SauceDemo

  Scenario: Compra exitosa de dos productos
    Given que el usuario inicia sesion con credenciales validas
    When agrega dos productos al carrito
    And visualiza el carrito
    And completa el formulario de compra
    And finaliza la compra
    Then deberia ver el mensaje "Thank you for your order!"

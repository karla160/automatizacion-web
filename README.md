# Automatizacion Web - SauceDemo (Serenity + Screenplay + Cucumber + Maven)

## Objetivo
Prueba funcional automatizada (E2E) del flujo de compra en https://www.saucedemo.com/:
- Login con: standard_user / secret_sauce
- Agregar 2 productos al carrito
- Ver carrito
- Completar formulario de compra
- Finalizar compra y validar: "THANK YOU FOR YOUR ORDER"

## Requisitos
- Java 17
- Maven 3.9+
- Google Chrome instalado

## Estructura
- `src/test/resources/features`: escenarios Gherkin
- `src/test/java/.../userinterfaces`: Targets (selectores)
- `src/test/java/.../tasks`: acciones (Screenplay Tasks)
- `src/test/java/.../questions`: validaciones (Questions)
- `src/test/java/.../stepdefinitions`: pasos Cucumber
- `src/test/java/.../runners`: runner Cucumber

## Ejecución
Desde la raíz del proyecto:

```bash
mvn clean verify -Dcucumber.filter.tags="@compra"
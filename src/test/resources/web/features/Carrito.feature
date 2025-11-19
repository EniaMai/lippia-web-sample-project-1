@Smoke
Feature: Gestion del carrito de compras

  @agregar_carrito
  Scenario: Agregar un producto al carrito
    Given estoy en la pagina de inicio de SauceDemo
    When ingreso el usuario "standard_user"
    And ingreso la contraseña "secret_sauce"
    And hago click en el boton "Login"
    When agrego al carrito el producto "Sauce Labs Backpack"
    Then el contador del carrito deberia mostrar "1"

  @eliminar_carrito
  Scenario: Eliminar un producto del carrito
    Given estoy en la pagina de inicio de SauceDemo
    When ingreso el usuario "standard_user"
    And ingreso la contraseña "secret_sauce"
    And hago click en el boton "Login"
    And agrego al carrito el producto "Sauce Labs Backpack"
    When elimino del carrito el producto "Sauce Labs Backpack"
    Then el contador del carrito deberia estar vacio
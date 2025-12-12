Feature: Validar carrito en SauceLabs app

  Background:
    Given estoy en la aplicación de SauceLabs

  @cart
  Scenario Outline: Agregar unidades y validar carrito
    And valido que carguen correctamente los productos en la galeria
    When agrego <UNIDADES> del siguiente producto "<PRODUCTO>"
    Then valido el carrito de compra actualice correctamente

    Examples:
      | PRODUCTO                  | UNIDADES |
      | Sauce Labs Backpack       | 1        |


      #| Sauce Labs Bolt T-Shirt   | 1        |
      #| Sauce Labs Bike Light     | 2        |

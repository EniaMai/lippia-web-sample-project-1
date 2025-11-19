@Smoke
Feature:  Login en SauceDemo

  @login_exitoso
    Scenario: Login exitoso con usuario valido
      Given estoy en la pagina de inicio de SauceDemo
      When ingreso el usuario "standard_user"
      And ingreso la contraseña "secret_sauce"
      And hago click en el boton "Login"
      Then deberia ver el titulo "Products"


     @login_error
      Scenario: Login con usuario bloqueado
      Given estoy en la pagina de inicio de SauceDemo
       When ingreso el usuario "locked_out_user"
        And ingreso la contraseña "secret_sauce"
        And hago click en el boton "Login"
        Then deberia ver el mensaje de error "Epic sadface: Sorry, this user has been locked out."

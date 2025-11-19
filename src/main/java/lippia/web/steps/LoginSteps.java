package lippia.web.steps;

import com.crowdar.core.PageSteps;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import lippia.web.services.LoginService;


public class LoginSteps extends PageSteps {

        @Given("^estoy en la pagina de inicio de SauceDemo$")
        public void login() {
            LoginService.navegarWeb();

        }

        @When("ingreso el usuario {string}")
        public void user(String username) {
            LoginService.completarUsuario(username);

        }

        @And("ingreso la contraseña {string}")
        public void password(String password) {
            LoginService.completarPassword(password);
        }

        @And("hago click en el boton {string}")
        public void click (String boton) {
            LoginService.clickBotonLogin();

        }

        @Then("deberia ver el titulo {string}")
        public void home (String titulo) {
            LoginService.verificarHomePage();

        }
    @Then("deberia ver el mensaje de error {string}")
    public void mensajeDeError(String mensajeEsperado) {
        LoginService.verificarMensajeError(mensajeEsperado);
    }


}


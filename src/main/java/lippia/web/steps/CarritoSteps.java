package lippia.web.steps;

import com.crowdar.core.PageSteps;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import lippia.web.services.CarritoService;

public class CarritoSteps extends PageSteps {

    @And("agrego al carrito el producto {string}")
    public void agregoProducto(String producto) {
        // solo tenemos backpack por ahora
        CarritoService.agregarBackpack();
    }

    @Then("el contador del carrito deberia mostrar {string}")
    public void verificarContador(String esperado) {
        CarritoService.verificarContador(esperado);
    }

    @When("elimino del carrito el producto {string}")
    public void eliminoProducto(String producto) {
        CarritoService.eliminarBackpack();
    }

    @Then("el contador del carrito deberia estar vacio")
    public void contadorVacio() {
        CarritoService.verificarContadorVacio();
    }
}


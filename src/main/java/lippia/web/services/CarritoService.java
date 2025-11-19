package lippia.web.services;

import com.crowdar.core.actions.ActionManager;
import lippia.web.constants.CarritoConstants;
import org.testng.Assert;

public class CarritoService extends ActionManager {
    public static void agregarBackpack() {
        click(CarritoConstants.BUTTON_ADD_BACKPACK);
    }

    public static void eliminarBackpack() {
        click(CarritoConstants.BUTTON_REMOVE_BACKPACK);
    }

    public static String obtenerContador() {
        if (isPresent(CarritoConstants.SHOPPING_CART_BADGE)) {
            return getText(CarritoConstants.SHOPPING_CART_BADGE);
        }
        return "";
    }

    public static void verificarContador(String esperado) {
        String actual = obtenerContador();
        Assert.assertEquals(actual, esperado, "El contador del carrito no coincide");
    }

    public static void verificarContadorVacio() {
        boolean existe = isPresent(CarritoConstants.SHOPPING_CART_BADGE);
        Assert.assertFalse(existe, "El contador deberia estar vacio");
    }

}

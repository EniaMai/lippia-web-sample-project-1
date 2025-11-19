package lippia.web.services;

import com.crowdar.core.PropertyManager;
import com.crowdar.core.actions.ActionManager;
import org.testng.Assert;
import lippia.web.constants.LoginConstants;

import static com.crowdar.core.actions.WebActionManager.navigateTo;

public class LoginService extends ActionManager {
    public static void navegarWeb(){
        navigateTo(PropertyManager.getProperty("web.base.url"));
    }
    public static void completarUsuario(String user){
        setInput(LoginConstants.INPUT_USER, user);
    }
    public static void completarPassword(String pass){
        setInput(LoginConstants.INPUT_PASSWORD, pass);
    }
    public static void  clickBotonLogin(){
        click(LoginConstants.BUTTON_LOGIN);
    }
    public static void verificarHomePage(){
        waitPresence(LoginConstants.HOME_PAGE_XPATH);
        Assert.assertTrue(getText(LoginConstants.HOME_PAGE_XPATH).contains("Products"), "No se encontro el elemento de la home page");
        Assert.assertEquals(getText(LoginConstants.HOME_PAGE_XPATH),"Products", "No se encontro el elemento de la home page" );
    }
    public static void  verificarMensajeError( String mensajeEsperado){
        waitPresence(LoginConstants.ERROR_BLOCK_LOGIN_XPATH);
        String mensajeActual = getText(LoginConstants.ERROR_BLOCK_LOGIN_XPATH);

        Assert.assertEquals(mensajeActual, mensajeEsperado,
                "El mensaje de error no coincide.");

    }


}

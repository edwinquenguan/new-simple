package org.example.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class LoginPage {

    public static final Target BTN_INICIAR_SESION_NAV = Target.the("Botón iniciar sesión de la barra de navegación")
            .located(By.id("loginNavBtn"));


    public static final Target INPUT_CORREO = Target.the("Campo de entrada para el correo electrónico")
            .located(By.id("loginEmail"));

    public static final Target INPUT_CONTRASENA = Target.the("Campo de entrada para la contraseña")
            .located(By.id("loginPassword"));

    public static final Target BTN_ENTRAR = Target.the("Botón Entrar del formulario de login")
            .located(By.cssSelector("#loginForm button[type='submit']"));


    public static final Target TEXTO_SALDO_MONEDERO = Target.the("Texto indicador del saldo en el monedero")
            .located(By.id("dbBalance"));
}
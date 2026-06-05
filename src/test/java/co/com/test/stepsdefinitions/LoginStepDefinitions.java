package co.com.test.stepsdefinitions;

import cucumber.api.DataTable;
import org.example.tasks.IniciarSesion;
import org.example.questions.ElDashboard;
import cucumber.api.java.es.Cuando;
import cucumber.api.java.es.Entonces;
import cucumber.api.java.es.Dado;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.actors.OnStage;

import java.util.List;
import java.util.Map;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.equalTo;

public class LoginStepDefinitions {

    @Dado("que el usuario se encuentra en la plataforma web de Billares Colpatria")
    public void abrirPlataformaWeb() {

        OnStage.theActorInTheSpotlight().wasAbleTo(
                Open.url("https://edwinquenguan.github.io/WEB-BC/")
        );
    }

    @Cuando("el usuario intenta iniciar sesión con sus credenciales")
    public void intentarIniciarSesion(DataTable dataTable) {
        List<Map<String, String>> filas = dataTable.asMaps(String.class, String.class);

        String correoUsuario = filas.get(0).get("usuario");
        String claveUsuario = filas.get(0).get("clave");

        OnStage.theActorInTheSpotlight().attemptsTo(
                IniciarSesion.conCredenciales(correoUsuario, claveUsuario)
        );
    }

    @Entonces("el usuario debería ver su panel de cuenta con el saldo disponible")
    public void verificarDashboardExitoso() {
        OnStage.theActorInTheSpotlight().should(
                seeThat("El monedero digital es visible", ElDashboard.esVisibleSuSaldo(), equalTo(true))
        );
    }
}
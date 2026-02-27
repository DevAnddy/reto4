package co.com.choucair.reto4.stepdefinitions;

import co.com.choucair.reto4.interactions.ClickLinkPorTextoOCargarMas;
import co.com.choucair.reto4.tasks.AbrirPaginaBancoBanistmo;
import io.cucumber.java.Before;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Y;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.JavaScriptClick;
import net.serenitybdd.screenplay.actions.Switch;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static co.com.choucair.reto4.userinterfaces.ActualidadEconomicaPage.BOTONVERMAS;
import static co.com.choucair.reto4.userinterfaces.ActualidadEconomicaPage.TITULOS;
import static co.com.choucair.reto4.userinterfaces.BancoBanistmoPage.*;
import static co.com.choucair.reto4.util.Constantes.TITULOBUSCADO;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class InformeSectorPetroleroStep {

    @Before
    public void setTheStage() {
        OnStage.setTheStage(new OnlineCast());
    }

    @Dado("que el usuario ingresa a la pagina de Banistmo")
    public void queElUsuarioIngresaALaPaginaDeBanistmo() {
        //Escribe aqui que convierte la frase en acciones
        OnStage.theActor("Anddy").wasAbleTo(
                AbrirPaginaBancoBanistmo.urlBancoBanistmo());
    }

    @Cuando("el usuario accede a la sección de corporativos")
    public void elUsuarioAccedeALaSecciónDeCorporativos() {
        OnStage.theActor("Anddy").wasAbleTo(
                WaitUntil.the(CORPORATIVOS, isVisible()),
                Click.on(CORPORATIVOS));

    }

    @Y("hace clic en capital inteligente")
    public void haceClicEnCapitalInteligente() {
        OnStage.theActor("Anddy").wasAbleTo(
                WaitUntil.the(CAPITALINTELIGENTE, isVisible()),
                Click.on(CAPITALINTELIGENTE));

    }

    @Y("hace clic en actualidad economica")
    public void haceClicEnActualidadEconomica() {
        OnStage.theActor("Anddy").wasAbleTo(Switch.toNewWindow(),
                //WaitUntil.the(ACTULIDADECONOMICA, isVisible()).forNoMoreThan(600).seconds(),
                JavaScriptClick.on(ACTULIDADECONOMICA));
    }

    @Y("hago clics en el boton ver mas publicaciones")
    public void hagoClicsEnElBotonVerMasPublicaciones() {
        OnStage.theActor("Anddy").wasAbleTo(ClickLinkPorTextoOCargarMas.con(TITULOS, BOTONVERMAS,
                TITULOBUSCADO, 30, java.time.Duration.ofSeconds(10)));
    }
}

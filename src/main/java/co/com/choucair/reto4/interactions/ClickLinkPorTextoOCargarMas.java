package co.com.choucair.reto4.interactions;

import net.serenitybdd.core.pages.WebElementFacade;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Scroll;
import net.serenitybdd.screenplay.targets.Target;
import net.serenitybdd.screenplay.waits.WaitUntil;

import java.time.Duration;
import java.util.List;
import java.util.Optional;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class ClickLinkPorTextoOCargarMas implements Interaction {
    private final Target items;
    private final Target showMore;
    private final String textoBuscado;
    private final int maxPaginas;
    private final Duration timeoutCarga;

    public ClickLinkPorTextoOCargarMas(Target items, Target showMore,
                                       String textoBuscado,
                                       int maxPaginas,
                                       Duration timeoutCarga) {
        this.items = items;
        this.showMore = showMore;
        this.textoBuscado = textoBuscado;
        this.maxPaginas = maxPaginas;
        this.timeoutCarga = timeoutCarga;
    }

    public static ClickLinkPorTextoOCargarMas con(Target items, Target showMore,
                                                  String textoBuscado,
                                                  int maxPaginas,
                                                  Duration timeoutCarga) {
        return Tasks.instrumented(ClickLinkPorTextoOCargarMas.class, items, showMore, textoBuscado, maxPaginas, timeoutCarga);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        int pagina = 0;

        while (pagina++ < maxPaginas) {

            List<WebElementFacade> visibles = items.resolveAllFor(actor);

            Optional<WebElementFacade> match = visibles.stream()
                    .filter(WebElementFacade::isVisible)
                    .filter(el -> el.getText().contains(textoBuscado))
                    .findFirst();

            if (match.isPresent()) {
                match.get().click();
                return;
            }

            // Si no está visible el botón mostrar más, termina
            actor.attemptsTo(ScrollHastaElFondo.ejecutar());
            actor.attemptsTo(Scroll.to(showMore));

            // Evitar click si está deshabilitado
            String ariaDisabled = showMore.resolveFor(actor).getAttribute("aria-disabled");
            String disabled = showMore.resolveFor(actor).getAttribute("disabled");
            if ("true".equalsIgnoreCase(ariaDisabled) || "true".equalsIgnoreCase(disabled)) {
                return;
            }

            int antes = visibles.size();

            actor.attemptsTo(
                    Click.on(showMore),
                    // Espera básica a que el botón siga visible (la página ya cambió)
                    WaitUntil.the(showMore, isVisible()).forNoMoreThan(timeoutCarga.toSeconds()).seconds()
            );

            // Esperar a que la lista crezca o al menos se repueble
            long start = System.currentTimeMillis();
            while (System.currentTimeMillis() - start < timeoutCarga.toMillis()) {
                int ahora = items.resolveAllFor(actor).size();
                if (ahora > antes || ahora > 0) break;
                try { Thread.sleep(200); } catch (InterruptedException ignored) {}
            }
        }

        // Opcional: puedes lanzar una aserción si quieres fallar el flujo cuando no se encuentra:
        // throw new AssertionError("No se encontró el texto '" + textoBuscado + "' después de " + maxPaginas + " páginas.");
    }
}

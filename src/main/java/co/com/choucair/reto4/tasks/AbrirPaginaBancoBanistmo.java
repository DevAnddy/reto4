package co.com.choucair.reto4.tasks;

import co.com.choucair.reto4.userinterfaces.BancoBanistmoPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Open;

public class AbrirPaginaBancoBanistmo implements Task {
    private BancoBanistmoPage bancobanistmopage;

    public static AbrirPaginaBancoBanistmo urlBancoBanistmo() {
        return Tasks.instrumented(AbrirPaginaBancoBanistmo.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Open.browserOn(bancobanistmopage)
        );
    }
}

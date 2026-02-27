package co.com.choucair.reto4.runner;


import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

@RunWith(CucumberWithSerenity.class)//usa serenity para correr los test
@CucumberOptions(
        features = "src/test/resources/features/informesectorpetrolero.feature",  //ruta del feature
        glue = "co.com.choucair.reto4.stepdefinitions",  //ruta de las stepdefinitions
        snippets = CucumberOptions.SnippetType.CAMELCASE,  //convierte los nombres de los metodos a camelcase
        tags = "@Userhistory1 or @Test"  //etiqueta para ejecutar solo ese test)
)
public class InformeSectorPetroleroRunnerTest {
}

package co.com.choucair.reto4.userinterfaces;


import net.serenitybdd.annotations.DefaultUrl;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;


@DefaultUrl("https://www.bancolombia.com/personas")
public class BancoBanistmoPage extends PageObject {

    public static final Target CORPORATIVOS = Target.the("Boton corporativos")
            .locatedBy("//a[@id='header-empresas']");

    public static final Target CAPITALINTELIGENTE = Target.the("Boton Capital Inteligente")
            .locatedBy("(//li[@class='header-menu_item'])[4]//a[@href='/empresas/capital-inteligente']");


    public static final Target ACTULIDADECONOMICA = Target.the("Boton de actualidad economica")
            .locatedBy("//a[.='Actualidad económica']");
}

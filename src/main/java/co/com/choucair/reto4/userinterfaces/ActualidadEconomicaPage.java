package co.com.choucair.reto4.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

public class ActualidadEconomicaPage {
    public static final Target TITULOS = Target.the("Boton corporativos")
            .locatedBy("//div[@id='capital_inteligente']//h2//a[@ng-href\n" +
                    "\n" +
                    "  and not(ancestor-or-self::*[\n" +
                    "\n" +
                    "    contains(concat(' ', normalize-space(@class), ' '), ' ng-hide ')\n" +
                    "\n" +
                    "    or @hidden\n" +
                    "\n" +
                    "    or @aria-hidden='true'\n" +
                    "\n" +
                    "    or contains(translate(@style,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'display:none')\n" +
                    "\n" +
                    "    or contains(translate(@style,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'visibility:hidden')\n" +
                    "\n" +
                    "  ])\n" +
                    "\n" +
                    "] \n");

    public static final Target BOTONVERMAS = Target.the("Boton ver mas")
            .locatedBy("//button[@id='verMas']");

}

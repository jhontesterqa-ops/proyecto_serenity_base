package com.ejemplo.proyecto_serenity_base.tasks;

import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import com.ejemplo.proyecto_serenity_base.userinterface.HomePage;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class OpenBrowser implements Task {

    public static OpenBrowser onStartPage() {
        return instrumented(OpenBrowser.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) { 
        actor.attemptsTo(
            Open.browserOn(new HomePage()));
    }
    
}

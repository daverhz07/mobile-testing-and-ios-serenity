package curso_mob.example.stepdefinitions;

import net.serenitybdd.junit5.SerenityJUnit5Extension;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import static curso_mob.example.userinterfaces.HomePage.BOTON_BUSCAR;
import static net.serenitybdd.screenplay.actors.OnStage.theActorCalled;

@ExtendWith(SerenityJUnit5Extension.class)
public class BuscarVideoEnYoutube {

    @Test
    public void buscarVideosFutbolYoutube(){
        OnStage.setTheStage(new OnlineCast());
        theActorCalled("Juan").attemptsTo(
                Click.on(BOTON_BUSCAR)
        );
    }
  }

package curso_mob.example.userinterfaces;

import io.appium.java_client.AppiumBy;
import net.serenitybdd.screenplay.targets.Target;

import static net.serenitybdd.screenplay.targets.Target.the;

public class HomePage {

    public static final Target BOTON_BUSCAR = the("Boton buscar Youtube").
            located(AppiumBy.xpath("//android.widget.ImageView[@content-desc='Search']"));

    public static final Target CAMPO_BUSCAR_VIDEO = the(" Campo para buscar video Youtube").
            located(AppiumBy.className("android.widger.EditText"));
}

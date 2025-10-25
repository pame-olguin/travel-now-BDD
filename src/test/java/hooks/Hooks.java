package hooks;

import io.cucumber.java.Before;
import io.cucumber.java.After;

public class Hooks {

    @Before
    public void setUp() {
        System.out.println("🚀 Iniciando entorno de prueba (setup)");
    }

    @After
    public void tearDown() {
        System.out.println("🧹 Finalizando entorno de prueba (teardown)");
    }
}

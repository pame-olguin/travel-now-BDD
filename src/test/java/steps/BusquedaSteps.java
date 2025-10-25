package steps;

import io.cucumber.java.en.*;

public class BusquedaSteps {

    @Given("el usuario accede a la página principal de TravelNow")
    public void accederPaginaPrincipal() {
        System.out.println("✅ Usuario accede a la página principal de TravelNow");
    }

    @When("el usuario busca un vuelo desde {string} hasta {string}")
    public void buscarVuelo(String origen, String destino) {
        System.out.println("🔍 Buscando vuelo desde " + origen + " hasta " + destino);
    }

    @Then("el sistema muestra una lista de vuelos disponibles")
    public void mostrarVuelos() {
        System.out.println("🛫 El sistema muestra vuelos disponibles");
    }
}

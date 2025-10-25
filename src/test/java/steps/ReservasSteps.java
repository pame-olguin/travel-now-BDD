package steps;

import io.cucumber.java.en.*;

public class ReservasSteps {

    @Given("el usuario ha iniciado sesión")
    public void usuarioHaIniciadoSesion() {
        System.out.println("🔐 Usuario autenticado");
    }

    @When("selecciona un vuelo disponible")
    public void seleccionaVuelo() {
        System.out.println("✈️ Usuario selecciona vuelo disponible");
    }

    @When("confirma la reserva")
    public void confirmaReserva() {
        System.out.println("✅ Usuario confirma la reserva");
    }

    @Then("el sistema muestra el mensaje {string}")
    public void sistemaMuestraMensaje(String mensaje) {
        System.out.println("📣 Mensaje del sistema: " + mensaje);
    }

    @Given("el usuario tiene una reserva activa")
    public void usuarioTieneReservaActiva() {
        System.out.println("📂 Usuario tiene reserva activa");
    }

    @When("solicita cancelar la reserva")
    public void solicitaCancelar() {
        System.out.println("🗑️ Usuario solicita cancelar la reserva");
    }
}

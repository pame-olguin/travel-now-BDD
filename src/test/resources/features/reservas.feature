@Reserva
Feature: Gestión de reservas
  Como usuario registrado
  Quiero poder reservar y cancelar vuelos
  Para administrar mis viajes fácilmente

  @HU-002
  Scenario: Crear una nueva reserva
    Given el usuario ha iniciado sesión
    When selecciona un vuelo disponible
    And confirma la reserva
    Then el sistema muestra el mensaje "Reserva creada exitosamente"

  @HU-003
  @Cancelacion
  Scenario: Cancelar una reserva existente
    Given el usuario tiene una reserva activa
    When solicita cancelar la reserva
    Then el sistema muestra el mensaje "Reserva cancelada correctamente"

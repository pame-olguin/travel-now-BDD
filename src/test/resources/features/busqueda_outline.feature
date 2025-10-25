@Busqueda @SmokeTest
Feature: Búsqueda de vuelos con distintos destinos
  Como usuario de TravelNow
  Quiero buscar vuelos entre diferentes ciudades
  Para comparar opciones de viaje fácilmente

  @HU-001
  Scenario Outline: Buscar vuelos entre distintas ciudades
    Given el usuario accede a la página principal de TravelNow
    When el usuario busca un vuelo desde "<origen>" hasta "<destino>"
    Then el sistema muestra una lista de vuelos disponibles

    Examples:
      | origen   | destino       |
      | Santiago | Lima          |
      | Santiago | Buenos Aires  |
      | Santiago | Bogotá        |

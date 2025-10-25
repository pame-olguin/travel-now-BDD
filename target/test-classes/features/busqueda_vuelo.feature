Feature: Búsqueda de vuelos
  Como usuario de TravelNow
  Quiero buscar vuelos entre dos ciudades
  Para poder planificar mi viaje fácilmente

  Scenario: Búsqueda simple de vuelo
    Given el usuario accede a la página principal de TravelNow
    When el usuario busca un vuelo desde "Santiago" hasta "Buenos Aires"
    Then el sistema muestra una lista de vuelos disponibles

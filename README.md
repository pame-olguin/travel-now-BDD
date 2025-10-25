# TravelNow BDD Project (Java + Cucumber)

Proyecto para evaluacion del módulo BDD del curso automatizacion de pruebas. Contiene escenarios Gherkin, Step Definitions, Hooks y un TestRunner.

## Estructura principal
```
travel-now-bdd/
├── pom.xml
├── README.md
└── src/
    └── test/
        ├── java/
        │   ├── steps/
        │   │   ├── BusquedaSteps.java
        │   │   └── ReservasSteps.java
        │   ├── hooks/
        │   │   └── Hooks.java
        │   └── runner/
        │       └── TestRunner.java
        └── resources/
            └── features/
                ├── busqueda_vuelo.feature
                ├── busqueda_outline.feature
                └── reservas.feature
```

## Ejecutar pruebas
Requiere JDK 11+ y Maven.

```bash
mvn clean test
```

Los reportes se generan en `target/` (html/json si está configurado en TestRunner).


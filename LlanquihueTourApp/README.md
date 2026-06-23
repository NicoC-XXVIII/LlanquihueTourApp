# Llanquihue Tour App

## Descripción del Proyecto
Aplicación desarrollada en Java para la gestión de tours turísticos de **Llanquihue Tour**.

El sistema permite cargar datos de tours y guías desde un archivo **Excel**, crear objetos con Programación Orientada a Objetos, aplicar filtros y mostrar información de manera organizada.

**Asignatura:** Desarrollo Orientado a Objetos I  
**Semana:** 5 - Evaluación Sumativa  
**Alumno:** [Nicolás Correa]

## Características Principales
- Lectura de datos desde archivo **Excel** (.xlsx) usando Apache POI
- Uso de **composición** entre clases (`Tour` y `Guia`)
- Encapsulación, constructores, getters, setters y validaciones básicas
- Uso de colecciones (`ArrayList`) y Streams para filtros
- Estructura modular por paquetes

## Estructura de Paquetes

src/
├── model/
│   ├── Tour.java
│   └── Guia.java
├── data/
│   └── GestorDatos.java
├── service/
│   └── TourService.java
├── ui/
│   └── Main.java
└── resources/
└── tours.xlsx

## Clases Implementadas

- **`model.Tour`** → Representa cada tour turístico (con composición a Guía)
- **`model.Guia`** → Representa los guías turísticos
- **`data.GestorDatos`** → Carga los datos desde Excel
- **`service.TourService`** → Lógica de negocio y filtros
- **`ui.Main`** → Clase principal de ejecución

## Tecnologías Utilizadas
- Java
- Apache POI (lectura de Excel)
- ArrayList y Java Streams
- Maven (gestión de dependencias)

## Instrucciones para Ejecutar

1. Abre el proyecto en **IntelliJ IDEA**.
2. Asegúrate de que el archivo `tours.xlsx` esté en `src/resources/`.
3. Ejecuta la clase `ui.Main.java`.
4. El programa cargará los datos y mostrará los tours con diferentes filtros.

## Ejemplo de Salida

Hoja encontrada: Sheet1
🎉 Se cargaron 5 tours correctamente del Excel.
=== TODOS LOS TOURS ===
Tour{nombre='Isla Huar', destino='Calbuco', fecha='2026-07-15', precio=1200.0, tipo='lacustre', guia=Juan Pérez}
=== TOURS CON PRECIO > $1000 ===
...
=== TOURS CON GUÍAS DE 5+ AÑOS DE EXPERIENCIA ===
...

## Requisitos Cumplidos
- Organización en paquetes funcionales
- Buenas prácticas POO (encapsulación, composición, validaciones)
- Lectura desde archivo Excel
- Uso de colecciones y filtros
- Estructura clara y modular

---

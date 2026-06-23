package cl.duoc.llanquihuetourapp.app;

import cl.duoc.llanquihuetourapp.data.GestorDatos;
import cl.duoc.llanquihuetourapp.model.Tour;
import cl.duoc.llanquihuetourapp.service.TourService;

import java.util.ArrayList;


/**
 * Clase principal de la aplicación LlanquihueTourApp.
 * <p>
 * Inicia el flujo del programa: carga los tours desde un archivo Excel,
 * los entrega al servicio de tours y muestra por consola los listados
 * y filtros disponibles.
 * </p>
 */
public class Main {

    /**
     * Punto de entrada de la aplicación.
     * <p>
     * Crea un {@link GestorDatos} para cargar los tours desde el archivo
     * {@code tours.xlsx}, instancia un {@link TourService} con la lista
     * obtenida y ejecuta las operaciones de visualización y filtrado.
     * </p>
     *
     * @param args argumentos de línea de comandos
     */
    public static void main(String[] args) {
        GestorDatos gestor = new GestorDatos();


        gestor.cargarDatosExcel("src/main/resources/tours.xlsx");

        ArrayList<Tour> tours = gestor.getTours();

        TourService tourService = new TourService(tours);
        tourService.mostrarTours();
        tourService.filtrarToursPorPrecioMayor(30000);
        tourService.filtrarToursPorTipo("cultural");
        tourService.filtrarPorExperienciaGuia(5);
    }
}
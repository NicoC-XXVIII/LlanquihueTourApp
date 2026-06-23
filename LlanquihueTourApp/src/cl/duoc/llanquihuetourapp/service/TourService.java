package cl.duoc.llanquihuetourapp.service;

import cl.duoc.llanquihuetourapp.model.*;
import java.util.ArrayList;


public class TourService {
    private ArrayList<Tour> tours;

    public TourService(ArrayList<Tour> tours) {
        this.tours = tours;
    }

    public void mostrarTours() {
        System.out.println("\n=== TODOS LOS TOURS ===");
        for (Tour t : tours) {
            System.out.println(t);
        }
    }

    public void filtrarToursPorPrecioMayor(double rangoPrecio) {
        System.out.println("\n=== TOURS CON PRECIO > $" + rangoPrecio + " ===");
        tours.stream()
                .filter(t -> t.getPrecio() > rangoPrecio)
                .forEach(System.out::println);
    }

    public void filtrarToursPorTipo(String tipo) {
        System.out.println("\n=== TOURS DE TIPO: " + tipo + " ===");
        tours.stream()
                .filter(t -> t.getTipo().equalsIgnoreCase(tipo))
                .forEach(System.out::println);
    }

    public void filtrarPorExperienciaGuia(int minAnios) {
        System.out.println("\n=== TOURS CON GUÍAS DE " + minAnios + "+ AÑOS DE EXPERIENCIA ===");
        tours.stream()
                .filter(t -> t.getGuia() != null && t.getGuia().getAniosDeExperiencia() >= minAnios)
                .forEach(System.out::println);
    }
}
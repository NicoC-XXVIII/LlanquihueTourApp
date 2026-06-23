package cl.duoc.llanquihuetourapp.data;

import cl.duoc.llanquihuetourapp.model.*;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;

public class GestorDatos {
    private ArrayList<Tour> tours;

    public GestorDatos() {
        this.tours = new ArrayList<>();
    }

    public void cargarDatosExcel(String ruta) {
        tours.clear();

        try (FileInputStream fis = new FileInputStream(ruta);
             Workbook workbook = new XSSFWorkbook(fis)) {

            Sheet sheet = workbook.getSheetAt(0);
            System.out.println("📊 Hoja encontrada: " + sheet.getSheetName());
            System.out.println("Total de filas en Excel: " + sheet.getLastRowNum());

            int filasCargadas = 0;


            for (int i = 1; i <= sheet.getLastRowNum(); i++) {
                Row row = sheet.getRow(i);
                if (row == null) {
                    System.out.println("Fila " + (i+1) + " vacía, saltando...");
                    continue;
                }

                try {

                    String nombre      = getStringCellValue(row.getCell(0));
                    String destino     = getStringCellValue(row.getCell(1));
                    String fecha       = getStringCellValue(row.getCell(2));
                    double precio      = getNumericCellValue(row.getCell(3));
                    String tipo        = getStringCellValue(row.getCell(4));

                    String rut         = getStringCellValue(row.getCell(5));
                    String nombreGuia  = getStringCellValue(row.getCell(6));
                    String idioma      = getStringCellValue(row.getCell(7));
                    String telefono    = getStringCellValue(row.getCell(8));
                    int experiencia    = (int) getNumericCellValue(row.getCell(9));

                    Guia guia = new Guia(rut, nombreGuia, idioma, telefono, experiencia);
                    Tour tour = new Tour(nombre, destino, fecha, precio, tipo, guia);

                    tours.add(tour);
                    filasCargadas++;

                    System.out.println("✅ Fila " + (i+1) + " cargada: " + nombre);

                } catch (Exception e) {
                    System.err.println("⚠️ Error en fila " + (i+1) + ": " + e.getMessage());
                }
            }

            System.out.println("\nSe cargaron " + filasCargadas + " tours correctamente del Excel.\n");

        } catch (IOException e) {
            System.err.println("Error al abrir el archivo Excel: " + e.getMessage());
            System.err.println("Verifica que el archivo exista en: " + ruta);
        }
    }

    // Métodos auxiliares para leer celdas de forma segura
    private String getStringCellValue(Cell cell) {
        if (cell == null) return "";
        try {
            return cell.getStringCellValue().trim();
        } catch (Exception e) {
            try {
                return String.valueOf(cell.getNumericCellValue()).trim();
            } catch (Exception ex) {
                return "";
            }
        }
    }

    private double getNumericCellValue(Cell cell) {
        if (cell == null) return 0.0;
        try {
            return cell.getNumericCellValue();
        } catch (Exception e) {
            try {
                return Double.parseDouble(cell.getStringCellValue());
            } catch (Exception ex) {
                return 0.0;
            }
        }
    }

    public ArrayList<Tour> getTours() {
        return tours;
    }
}
package cl.duoc.llanquihuetourapp.model;


/**
 * Representa al guía turístico asignado a un {@link Tour}.
 * <p>
 * Contiene la información personal y profesional del guía, como su
 * RUT, nombre, idioma, teléfono de contacto y años de experiencia.
 * </p>
 */
public class Guia {
    private String rut;
    private String nombreGuia;
    private String idioma;
    private String telefono;
    private int aniosDeExperiencia;

    /**
     * Crea un nuevo guía turístico.
     * <p>
     * Aplica validaciones básicas: el RUT y el nombre se reemplazan por
     * valores por defecto si vienen vacíos o nulos, el idioma adopta
     * "Español" cuando no se indica y los años de experiencia se acotan
     * a un mínimo de cero.
     * </p>
     *
     * @param rut RUT del guía
     * @param nombre nombre completo del guía
     * @param idioma idioma principal en que ofrece el tour
     * @param telefono número de contacto del guía
     * @param aniosDeExperiencia años de experiencia como guía turístico
     */
    public Guia(String rut, String nombre, String idioma,
                String telefono, int aniosDeExperiencia) {
        this.rut = validarRut(rut);
        this.nombreGuia = validarNombre(nombre);
        this.idioma = idioma != null ? idioma : "Español";
        this.telefono = "0000000000";
        this.aniosDeExperiencia = Math.max(0, aniosDeExperiencia);
    }

    private String validarRut(String rut) {
        return (rut == null || rut.trim().isEmpty()) ? "Sin rut" : rut.trim();
    }

    private String validarNombre(String nombre) {
        return (nombre == null || nombre.trim().isEmpty()) ? "Sin nombre" : nombre.trim();
    }

    /**
     * Obtiene el RUT del guía.
     *
     * @return RUT del guía
     */
    public String getRut() {
        return rut;
    }

    /**
     * Obtiene el nombre del guía.
     *
     * @return nombre del guía
     */
    public String getNombreGuia() {
        return nombreGuia;
    }

    /**
     * Obtiene el idioma principal del guía.
     *
     * @return idioma del guía
     */
    public String getIdioma() {
        return idioma;
    }

    /**
     * Obtiene el teléfono de contacto del guía.
     *
     * @return teléfono del guía
     */
    public String getTelefono() {
        return telefono;
    }

    /**
     * Obtiene los años de experiencia del guía.
     *
     * @return años de experiencia
     */
    public int getAniosDeExperiencia() {
        return aniosDeExperiencia;
    }

    /**
     * Modifica el RUT del guía.
     *
     * @param rut nuevo RUT
     */
    public void setrut(String rut) {
        this.rut = rut;
    }

    /**
     * Modifica el nombre del guía.
     *
     * @param nombreGuia nuevo nombre
     */
    public void setNombreGuia(String nombreGuia) {
        this.nombreGuia = nombreGuia;
    }

    /**
     * Modifica el idioma del guía.
     *
     * @param idioma nuevo idioma
     */
    public void setIdioma(String idioma) {
        this.idioma = idioma;
    }

    /**
     * Modifica el teléfono del guía.
     *
     * @param telefono nuevo teléfono
     */
    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    /**
     * Modifica los años de experiencia del guía.
     *
     * @param aniosDeExperiencia nuevos años de experiencia
     */
    public void setAniosDeExperiencia(int aniosDeExperiencia) {
        this.aniosDeExperiencia = aniosDeExperiencia;
    }

    /**
     * Devuelve una representación en texto del guía.
     *
     * @return cadena con los datos principales del guía
     */
    @Override
    public String toString() {
        return "Guia{" +
                "rut=" + rut + ", nombre=" + nombreGuia +
                ", idioma=" + idioma + ", telefono=" + telefono +
                ", aniosDeExperiencia=" + aniosDeExperiencia +
                '}';
    }
}

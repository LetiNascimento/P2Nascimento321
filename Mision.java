package model;

import java.io.Serializable;
/**
 * Representa una misión de la central de Vice City.
 */
public class Mision implements Comparable<Mision>, Serializable, CSVSerializable {

    private final int id;
    private String nombre;
    private String ubicacion;
    private double recompensa;
    private int dificultad;
    private TipoMision tipo;
    private EstadoMision estado;

    public Mision(int id, String nombre, String ubicacion, double recompensa, int dificultad, TipoMision tipo, EstadoMision estado) {

        validarRecompensa(recompensa);
        validarDificultad(dificultad);

        this.id = id;
        this.nombre = nombre;
        this.ubicacion = ubicacion;
        this.recompensa = recompensa;
        this.dificultad = dificultad;
        this.tipo = tipo;
        this.estado = estado;

    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public double getRecompensa() {
        return recompensa;
    }

    public int getDificultad() {
        return dificultad;
    }

    public TipoMision getTipo() {
        return tipo;
    }

    public EstadoMision getEstado() {
        return estado;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    public void setRecompensa(double recompensa) {
        validarRecompensa(recompensa);
        this.recompensa = recompensa;
    }

    public void setDificultad(int dificultad) {
        validarDificultad(dificultad);
        this.dificultad = dificultad;
    }

    public void setTipo(TipoMision tipo) {
        this.tipo = tipo;
    }

    public void setEstado(EstadoMision estado) {
        this.estado = estado;
    }

    private void validarRecompensa(double recompensa) {
        if (recompensa < 0) {
            throw new IllegalArgumentException("La recompensa no puede ser negativa");
        }
    }

    private void validarDificultad(int dificultad) {
        if (dificultad < 1 || dificultad > 5) {
            throw new IllegalArgumentException("La dificultad debe estar entre 1 y 5");
        }
    }

    @Override
    public int compareTo(Mision otraMision) {
        return Integer.compare(this.id, otraMision.id);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        Mision otraMision = (Mision) obj;
        return id == otraMision.id;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }
    
    /* 
    Define como se muestra la misión al imprimirla
     */
    @Override
    public String toString() {
        return "Mision{"
                + "id=" + id
                + ", nombre='" + nombre + '\''
                + ", ubicacion=" + ubicacion + '\''
                + ", recompensa=" + recompensa
                + ", dificultad=" + dificultad
                + ", tipo=" + tipo
                + ", estado=" + estado
                + '}';
    }
    
    @Override
    public String toCSV() {
        return  id
                + "," + nombre + ","
                + ubicacion + ","
                + recompensa + ","
                + dificultad + ","
                + tipo + ","
                + estado;
    }
    
    private static final String CSV_HEADER = "id,nombre,ubicacion,recompensa,dificultad,tipo,estado";
   
    public static String getCSVHeader(){
        return CSV_HEADER;
    }
    
    public static Mision fromCSV(String linea){
        String[] campos = linea.split(",", -1);
        return new Mision(
    Integer.parseInt(campos[0]),campos[1],campos[2],
    Double.parseDouble(campos[3]),
    Integer.parseInt(campos[4]),
    TipoMision.valueOf(campos[5]),
    EstadoMision.valueOf(campos[6]));
        
        
    }


}

public class Miembro {
    private String nombre;
    private int id;
    private String tipoMembresia;
    private Entrenador entrenadorAsignado;
    private Rutina rutinaAsignada;
    
    public Miembro(String nombre, int id, String tipoMembresia) {
        this.nombre = nombre;
        this.id = id;
        this.tipoMembresia = tipoMembresia;
        this.entrenadorAsignado = null;
        this.rutinaAsignada = null;
    }
    
    public String getNombre() {
        return nombre;
    }
    
    public int getId() {
        return id;
    }
    
    public String getTipoMembresia() {
        return tipoMembresia;
    }
    
    public Entrenador getEntrenador() {
        return entrenadorAsignado;
    }
    
    public Rutina getRutina() {
        return rutinaAsignada;
    }
    
    public void setEntrenador(Entrenador entrenador) {
        this.entrenadorAsignado = entrenador;
    }
    
    public void setRutina(Rutina rutina) {
        this.rutinaAsignada = rutina;
    }
}
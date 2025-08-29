public class Rutina {
    private String nombre;
    private int id;
    private String descripcion;
    private int numeroPracticantes;
    private boolean activa;
    
    public Rutina(String nombre, int id, String descripcion) {
        this.nombre = nombre;
        this.id = id;
        this.descripcion = descripcion;
        this.numeroPracticantes = 0;
        this.activa = true;
    }
    
    public String getNombre() {
        return nombre;
    }
    
    public int getId() {
        return id;
    }
    
    public String getDescripcion() {
        return descripcion;
    }
    
    public int getNumeroPracticantes() {
        return numeroPracticantes;
    }
    
    public boolean isActiva() {
        return activa;
    }
    
    public void setActiva(boolean activa) {
        this.activa = activa;
    }
    
    public void incrementarPracticantes() {
        this.numeroPracticantes++;
    }
}
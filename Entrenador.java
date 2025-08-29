public class Entrenador {
    private String nombre;
    private int id;
    private String especialidad;
    private int numeroAlumnos;
    
    public Entrenador(String nombre, int id, String especialidad) {
        this.nombre = nombre;
        this.id = id;
        this.especialidad = especialidad;
        this.numeroAlumnos = 0;
    }
    
    public String getNombre() {
        return nombre;
    }
    
    public int getId() {
        return id;
    }
    
    public String getEspecialidad() {
        return especialidad;
    }
    
    public int getNumeroAlumnos() {
        return numeroAlumnos;
    }
    
    public void incrementarAlumnos() {
        this.numeroAlumnos++;
    }
}
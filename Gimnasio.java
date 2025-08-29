import java.util.ArrayList;
public class Gimnasio {
    private ArrayList<Miembro> miembros;
    private ArrayList<Entrenador> entrenadores;
    private ArrayList<Rutina> rutinas;
    
    public Gimnasio() {
        miembros = new ArrayList<Miembro>();
        entrenadores = new ArrayList<Entrenador>();
        rutinas = new ArrayList<Rutina>();
    }
    
    public void agregarMiembro(Miembro miembro) {
        miembros.add(miembro);
    }
    
    public void agregarEntrenador(Entrenador entrenador) {
        entrenadores.add(entrenador);
    }
    
    public void agregarRutina(Rutina rutina) {
        rutinas.add(rutina);
    }
    
    public void asignarEntrenadorMiembro(int idMiembro, int idEntrenador) {
        Miembro miembro = null;
        Entrenador entrenador = null;
        
        for (int i = 0; i < miembros.size(); i++) {
            if (miembros.get(i).getId() == idMiembro) {
                miembro = miembros.get(i);
            }
        }
        
        for (int i = 0; i < entrenadores.size(); i++) {
            if (entrenadores.get(i).getId() == idEntrenador) {
                entrenador = entrenadores.get(i);
            }
        }
        
        if (miembro != null && entrenador != null) {
            miembro.setEntrenador(entrenador);
            entrenador.incrementarAlumnos();
        }
    }
    
    public void asignarRutinaMiembro(int idMiembro, int idRutina) {
        Miembro miembro = null;
        Rutina rutina = null;
        
        for (int i = 0; i < miembros.size(); i++) {
            if (miembros.get(i).getId() == idMiembro) {
                miembro = miembros.get(i);
            }
        }
        
        for (int i = 0; i < rutinas.size(); i++) {
            if (rutinas.get(i).getId() == idRutina) {
                rutina = rutinas.get(i);
            }
        }
        
        if (miembro != null && rutina != null) {
            miembro.setRutina(rutina);
            rutina.incrementarPracticantes();
        }
    }
    
    public String getRutinaConMasPracticantes() {
        if (rutinas.size() == 0) {
            return "No hay ninguna rutina registrada";
        }
        
        Rutina rutinaMasPopular = rutinas.get(0);
        for (int i = 1; i < rutinas.size(); i++) {
            if (rutinas.get(i).getNumeroPracticantes() > rutinaMasPopular.getNumeroPracticantes()) {
                rutinaMasPopular = rutinas.get(i);
            }
        }
        
        return rutinaMasPopular.getNombre() + "(" + rutinaMasPopular.getNumeroPracticantes() + " practicantes)";
    }
    
    public int getTotalRutinasActivas() {
        int contador = 0;
        for (int i = 0; i < rutinas.size(); i++) {
            if (rutinas.get(i).isActiva()) {
                contador++;
            }
        }
        return contador;
    }
    
    public String getEntrenadorConMasAlumnos() {
        if (entrenadores.size() == 0) {
            return "No hay entrenadores registrados";
        }
        
        Entrenador entrenadorConMasAlumnos = entrenadores.get(0);
        for (int i = 1; i < entrenadores.size(); i++) {
            if (entrenadores.get(i).getNumeroAlumnos() > entrenadorConMasAlumnos.getNumeroAlumnos()) {
                entrenadorConMasAlumnos = entrenadores.get(i);
            }
        }
        
        return entrenadorConMasAlumnos.getNombre() + "(" + entrenadorConMasAlumnos.getNumeroAlumnos() + " alumnos)";
    }
}
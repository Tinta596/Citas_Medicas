package Main.DB;

import Main.Models.Citas;
import java.util.ArrayList;
import java.util.List;

public class CitasDB {
    private static List<Citas> citas;
    private static int contadorId;
    
    static {
        citas = new ArrayList<>();
        contadorId = 1;
    }
    
    // Getters para acceder a los datos
    public static List<Citas> getCitas() {
        return citas;
    }
    
    public static int getContadorId() {
        return contadorId;
    }
    
    public static void setContadorId(int contador) {
        contadorId = contador;
    }
    
    public static List<Citas> obtenerListaCitas() {
        return new ArrayList<>(citas);
    }
    
    public static void agregarCita(Citas cita) {
        cita.setId(contadorId++);
        citas.add(cita);
    }
    
    public static boolean actualizarCita(Citas citaActualizada) {
        for (int i = 0; i < citas.size(); i++) {
            if (citas.get(i).getId() == citaActualizada.getId()) {
                citas.set(i, citaActualizada);
                return true;
            }
        }
        return false;
    }
    
    public static boolean eliminarCita(int id) {
        for (int i = 0; i < citas.size(); i++) {
            if (citas.get(i).getId() == id) {
                citas.remove(i);
                return true;
            }
        }
        return false;
    }
    
    public static Citas buscarCitaPorId(int id) {
        for (Citas cita : citas) {
            if (cita.getId() == id) {
                return cita;
            }
        }
        return null;
    }
    
    public static void limpiarCitas() {
        citas.clear();
        contadorId = 1;
    }
}
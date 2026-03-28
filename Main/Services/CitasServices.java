package Main.Services;

import Main.DB.*;
import Main.Models.Citas;
import Main.Models.Citas.EstadoCita;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

public class CitasServices {
    private DateTimeFormatter dateFormatter;
    private DateTimeFormatter timeFormatter;
    
    public CitasServices() {
        this.dateFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        this.timeFormatter = DateTimeFormatter.ofPattern("HH:mm");
    }
    
    // Validaciones
    public boolean validarCamposObligatorios(String paciente, String doctor, String especialidad, 
                                              String fecha, String hora) {
        if (paciente == null || paciente.trim().isEmpty()) return false;
        if (doctor == null || doctor.trim().isEmpty()) return false;
        if (especialidad == null || especialidad.trim().isEmpty()) return false;
        if (fecha == null || fecha.trim().isEmpty()) return false;
        if (hora == null || hora.trim().isEmpty()) return false;
        return true;
    }
    
    public boolean validarFormatoFecha(String fecha) {
        try {
            LocalDate.parse(fecha, dateFormatter);
            return true;
        } catch (DateTimeParseException e) {
            return false;
        }
    }
    
    public boolean validarFormatoHora(String hora) {
        try {
            LocalTime.parse(hora, timeFormatter);
            return true;
        } catch (DateTimeParseException e) {
            return false;
        }
    }
    
    public boolean validarFechaNoPasada(String fechaStr) {
        try {
            LocalDate fecha = LocalDate.parse(fechaStr, dateFormatter);
            return !fecha.isBefore(LocalDate.now());
        } catch (DateTimeParseException e) {
            return false;
        }
    }
    
    public boolean validarEstado(String estado) {
        if (estado == null) return false;
        for (EstadoCita e : EstadoCita.values()) {
            if (e.getDescripcion().equals(estado) || e.name().equals(estado)) {
                return true;
            }
        }
        return false;
    }
    
    // CRUD
    public List<Citas> obtenerTodas() {
        return CitasDB.obtenerListaCitas();
    }
    
    public Citas obtenerPorId(int id) {
        return CitasDB.buscarCitaPorId(id);
    }
    
    public boolean agregarCita(String paciente, String doctor, String especialidad, 
                                String fechaStr, String horaStr, String estadoStr, String observaciones) {
        // Validaciones
        if (!validarCamposObligatorios(paciente, doctor, especialidad, fechaStr, horaStr)) {
            return false;
        }
        if (!validarFormatoFecha(fechaStr)) {
            return false;
        }
        if (!validarFormatoHora(horaStr)) {
            return false;
        }
        if (!validarFechaNoPasada(fechaStr)) {
            return false;
        }
        if (!validarEstado(estadoStr)) {
            return false;
        }
        
        try {
            LocalDate fecha = LocalDate.parse(fechaStr, dateFormatter);
            LocalTime hora = LocalTime.parse(horaStr, timeFormatter);
            EstadoCita estado = EstadoCita.fromString(estadoStr);
            
            Citas cita = new Citas();
            cita.setPaciente(paciente.trim());
            cita.setDoctor(doctor.trim());
            cita.setEspecialidad(especialidad.trim());
            cita.setFecha(fecha);
            cita.setHora(hora);
            cita.setEstado(estado);
            cita.setObservaciones(observaciones != null ? observaciones.trim() : "");
            
            CitasDB.agregarCita(cita);
            return true;
        } catch (Exception ex) {
            return false;
        }
    }
    
    public boolean actualizarCita(int id, String paciente, String doctor, String especialidad,
                                   String fechaStr, String horaStr, String estadoStr, String observaciones) {
        // Validaciones
        if (!validarCamposObligatorios(paciente, doctor, especialidad, fechaStr, horaStr)) {
            return false;
        }
        if (!validarFormatoFecha(fechaStr)) {
            return false;
        }
        if (!validarFormatoHora(horaStr)) {
            return false;
        }
        if (!validarEstado(estadoStr)) {
            return false;
        }
        
        Citas existente = CitasDB.buscarCitaPorId(id);
        if (existente == null) {
            return false;
        }
        
        try {
            LocalDate fecha = LocalDate.parse(fechaStr, dateFormatter);
            LocalTime hora = LocalTime.parse(horaStr, timeFormatter);
            EstadoCita estado = EstadoCita.fromString(estadoStr);
            
            Citas cita = new Citas();
            cita.setId(id);
            cita.setPaciente(paciente.trim());
            cita.setDoctor(doctor.trim());
            cita.setEspecialidad(especialidad.trim());
            cita.setFecha(fecha);
            cita.setHora(hora);
            cita.setEstado(estado);
            cita.setObservaciones(observaciones != null ? observaciones.trim() : "");
            
            return CitasDB.actualizarCita(cita);
        } catch (Exception e) {
            return false;
        }
    }
    
    public boolean eliminarCita(int id) {
        Citas existente = CitasDB.buscarCitaPorId(id);
        if (existente == null) {
            return false;
        }
        return CitasDB.eliminarCita(id);
    }
    
    // Búsquedas
    public List<Citas> buscarPorPaciente(String paciente) {
        List<Citas> resultado = new ArrayList<>();
        if (paciente == null || paciente.trim().isEmpty()) {
            return resultado;
        }
        String busqueda = paciente.trim().toLowerCase();
        for (Citas cita : CitasDB.obtenerListaCitas()) {
            if (cita.getPaciente().toLowerCase().contains(busqueda)) {
                resultado.add(cita);
            }
        }
        return resultado;
    }
    
    public List<Citas> buscarPorDoctor(String doctor) {
        List<Citas> resultado = new ArrayList<>();
        if (doctor == null || doctor.trim().isEmpty()) {
            return resultado;
        }
        String busqueda = doctor.trim().toLowerCase();
        for (Citas cita : CitasDB.obtenerListaCitas()) {
            if (cita.getDoctor().toLowerCase().contains(busqueda)) {
                resultado.add(cita);
            }
        }
        return resultado;
    }
    
    public List<Citas> buscarPorEstado(String estadoStr) {
        List<Citas> resultado = new ArrayList<>();
        if (!validarEstado(estadoStr)) {
            return resultado;
        }
        EstadoCita estado = EstadoCita.fromString(estadoStr);
        for (Citas cita : CitasDB.obtenerListaCitas()) {
            if (cita.getEstado() == estado) {
                resultado.add(cita);
            }
        }
        return resultado;
    }
    
    public List<Citas> buscarPorFecha(String fechaStr) {
        List<Citas> resultado = new ArrayList<>();
        if (!validarFormatoFecha(fechaStr)) {
            return resultado;
        }
        LocalDate fecha = LocalDate.parse(fechaStr, dateFormatter);
        for (Citas cita : CitasDB.obtenerListaCitas()) {
            if (cita.getFecha().equals(fecha)) {
                resultado.add(cita);
            }
        }
        return resultado;
    }
    
    public int contarTotal() {
        return CitasDB.obtenerListaCitas().size();
    }
    
    public int contarPorEstado(String estadoStr) {
        if (!validarEstado(estadoStr)) {
            return 0;
        }
        EstadoCita estado = EstadoCita.fromString(estadoStr);
        int count = 0;
        for (Citas cita : CitasDB.obtenerListaCitas()) {
            if (cita.getEstado() == estado) {
                count++;
            }
        }
        return count;
    }

    public DateTimeFormatter getDateFormatter() {
    return dateFormatter;
    }

    public DateTimeFormatter getTimeFormatter() {
        return timeFormatter;
    }
}
package Main.Models;

import java.time.LocalDate;
import java.time.LocalTime;

public class Citas {
    private int id;
    private String paciente;
    private String doctor;
    private String especialidad;
    private LocalDate fecha;
    private LocalTime hora;
    private EstadoCita estado;
    private String observaciones;
    
    public enum EstadoCita {
        PENDIENTE("Pendiente"),
        COMPLETADA("Completada"),
        CANCELADA("Cancelada");
        
        private String descripcion;
        
        EstadoCita(String descripcion) {
            this.descripcion = descripcion;
        }
        
        public String getDescripcion() {
            return descripcion;
        }
        
        @Override
        public String toString() {
            return descripcion;
        }
        
        public static EstadoCita fromString(String texto) {
            if (texto == null) return PENDIENTE;
            for (EstadoCita e : EstadoCita.values()) {
                if (e.descripcion.equalsIgnoreCase(texto) || e.name().equalsIgnoreCase(texto)) {
                    return e;
                }
            }
            return PENDIENTE;
        }
    }
    
    public Citas() {
        this.estado = EstadoCita.PENDIENTE;
        this.observaciones = "";
    }
    
    public Citas(int id, String paciente, String doctor, String especialidad, 
                LocalDate fecha, LocalTime hora, EstadoCita estado, String observaciones) {
        this.id = id;
        this.paciente = paciente;
        this.doctor = doctor;
        this.especialidad = especialidad;
        this.fecha = fecha;
        this.hora = hora;
        this.estado = estado;
        this.observaciones = observaciones;
    }
    
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public String getPaciente() {
        return paciente;
    }
    
    public void setPaciente(String paciente) {
        this.paciente = paciente;
    }
    
    public String getDoctor() {
        return doctor;
    }
    
    public void setDoctor(String doctor) {
        this.doctor = doctor;
    }
    
    public String getEspecialidad() {
        return especialidad;
    }
    
    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }
    
    public LocalDate getFecha() {
        return fecha;
    }
    
    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }
    
    public LocalTime getHora() {
        return hora;
    }
    
    public void setHora(LocalTime hora) {
        this.hora = hora;
    }
    
    public EstadoCita getEstado() {
        return estado;
    }
    
    public void setEstado(EstadoCita estado) {
        this.estado = estado;
    }
    
    public void setEstado(String estado) {
        this.estado = EstadoCita.fromString(estado);
    }
    
    public String getObservaciones() {
        return observaciones;
    }
    
    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }
    
    public String getEstadoDescripcion() {
        return estado.getDescripcion();
    }
}
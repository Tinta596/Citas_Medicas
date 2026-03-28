package Main.Controller;

import Main.Models.Citas;
import Main.Models.Citas.EstadoCita;
import Main.Services.CitasServices;

import javax.swing.table.DefaultTableModel;
import java.util.List;

public class CitasController {
    private CitasServices service;
    private DefaultTableModel tableModel;
    
    public CitasController(DefaultTableModel tableModel) {
        this.service = new CitasServices();
        this.tableModel = tableModel;
    }
    
    public void cargarTodasCitas() {
        tableModel.setRowCount(0);
        List<Citas> citas = service.obtenerTodas();
        for (Citas cita : citas) {
            agregarFilaATabla(cita);
        }
    }
    
    public boolean agregarCita(String paciente, String doctor, String especialidad, 
                                String fecha, String hora, String estado, String observaciones) {
        boolean resultado = service.agregarCita(paciente, doctor, especialidad, fecha, hora, estado, observaciones);
        if (resultado) {
            cargarTodasCitas();
        }
        return resultado;
    }
    
    public boolean actualizarCita(int id, String paciente, String doctor, String especialidad,
                                   String fecha, String hora, String estado, String observaciones) {
        boolean resultado = service.actualizarCita(id, paciente, doctor, especialidad, fecha, hora, estado, observaciones);
        if (resultado) {
            cargarTodasCitas();
        }
        return resultado;
    }
    
    public boolean eliminarCita(int id) {
        boolean resultado = service.eliminarCita(id);
        if (resultado) {
            cargarTodasCitas();
        }
        return resultado;
    }
    
    public void buscarPorPaciente(String paciente) {
        tableModel.setRowCount(0);
        List<Citas> citas = service.buscarPorPaciente(paciente);
        for (Citas cita : citas) {
            agregarFilaATabla(cita);
        }
    }
    
    public void buscarPorDoctor(String doctor) {
        tableModel.setRowCount(0);
        List<Citas> citas = service.buscarPorDoctor(doctor);
        for (Citas cita : citas) {
            agregarFilaATabla(cita);
        }
    }
    
    public void buscarPorEstado(String estado) {
        tableModel.setRowCount(0);
        List<Citas> citas = service.buscarPorEstado(estado);
        for (Citas cita : citas) {
            agregarFilaATabla(cita);
        }
    }
    
    public void buscarPorFecha(String fecha) {
        tableModel.setRowCount(0);
        List<Citas> citas = service.buscarPorFecha(fecha);
        for (Citas cita : citas) {
            agregarFilaATabla(cita);
        }
    }
    
    public int obtenerTotalCitas() {
        return service.contarTotal();
    }
    
    public int obtenerCitasPorEstado(String estado) {
        return service.contarPorEstado(estado);
    }
    
    public Citas obtenerCitaSeleccionada(int fila) {
        if (fila >= 0 && fila < tableModel.getRowCount()) {
            int id = (int) tableModel.getValueAt(fila, 0);
            return service.obtenerPorId(id);
        }
        return null;
    }
    
    public boolean validarCampos(String paciente, String doctor, String especialidad, String fecha, String hora) {
        return service.validarCamposObligatorios(paciente, doctor, especialidad, fecha, hora);
    }
    
    public boolean validarFecha(String fecha) {
        return service.validarFormatoFecha(fecha);
    }
    
    public boolean validarHora(String hora) {
        return service.validarFormatoHora(hora);
    }
    
    public boolean validarFechaNoPasada(String fecha) {
        return service.validarFechaNoPasada(fecha);
    }
    
    public boolean validarEstado(String estado) {
        return service.validarEstado(estado);
    }
    
    private void agregarFilaATabla(Citas cita) {
        Object[] fila = {
            cita.getId(),
            cita.getPaciente(),
            cita.getDoctor(),
            cita.getEspecialidad(),
            cita.getFecha().format(service.getDateFormatter()),
            cita.getHora().format(service.getTimeFormatter()),
            cita.getEstadoDescripcion(),
            cita.getObservaciones()
        };
        tableModel.addRow(fila);
    }
}
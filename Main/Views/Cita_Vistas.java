package Main.Views;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;

public class Cita_Vistas extends JFrame {
    private JTextField txtPaciente, txtDoctor, txtEspecialidad, txtFecha, txtHora, txtNota;
    private JComboBox<String> cmbEstado;
    private JButton btnAgendar, btnActualizar, btnEliminar, btnLimpiar, btnCargarFila;
    private JButton btnListaCitas, btnVerPacientes, btnVerDoctores, btnVerEspecialidades, btnReportes;
    private DefaultTableModel tableModel;
    private JTable tablaCitas;
    private JLabel lblTituloPanelForm;
    private JLabel lblTotalCitas;
 
    private static final Color TEAL       = new Color(10, 140, 140);
    private static final Color TEAL_DARK  = new Color(5, 100, 105);
    private static final Color TEAL_LIGHT = new Color(230, 248, 248);
    private static final Color FONDO      = new Color(243, 246, 249);
    private static final Color BORDE      = new Color(205, 215, 225);
    private static final Color TEXTO      = new Color(30, 45, 65);
    private static final Color MUTED      = new Color(110, 130, 155);
    private static final Color ROJO       = new Color(210, 55, 55);
    private static final Color AMARILLO   = new Color(200, 140, 10);
    private static final Color VERDE      = new Color(40, 140, 80);
    private static final Color AZUL       = new Color(30, 120, 180);
    private static final Color MORADO     = new Color(140, 90, 140);
 
    public Cita_Vistas() {
        setTitle("CitaMed — Gestión de Citas Médicas");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        getContentPane().setBackground(FONDO);
        setLayout(new BorderLayout());
 
        add(buildHeader(),  BorderLayout.NORTH);
        add(buildCenter(),  BorderLayout.CENTER);
        add(buildBottomBar(), BorderLayout.SOUTH);
 
        cargarDatosDemo();
        pack();
        setMinimumSize(new Dimension(1150, 700));
        setLocationRelativeTo(null);
    }
 
    private JPanel buildHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(TEAL_DARK);
        header.setBorder(new EmptyBorder(0, 24, 0, 20));
        header.setPreferredSize(new Dimension(0, 65));
 
        // Panel izquierdo - Logo y título
        JPanel izq = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 0));
        izq.setOpaque(false);
 
        JLabel cruz = new JLabel("✚");
        cruz.setFont(new Font("Segoe UI", Font.BOLD, 24));
        cruz.setForeground(new Color(100, 230, 210));
 
        JPanel textStack = new JPanel();
        textStack.setLayout(new BoxLayout(textStack, BoxLayout.Y_AXIS));
        textStack.setOpaque(false);
 
        JLabel titulo = new JLabel("CitaMed");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 20));
        titulo.setForeground(Color.WHITE);
 
        JLabel sub = new JLabel("Sistema de gestión de citas médicas");
        sub.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        sub.setForeground(new Color(160, 215, 215));
 
        textStack.add(titulo);
        textStack.add(sub);
        izq.add(cruz);
        izq.add(textStack);
        header.add(izq, BorderLayout.WEST);
 
        // Panel derecho - Información
        JPanel rightPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        rightPanel.setOpaque(false);
        JLabel info = new JLabel("Consultorios Médicos Generales");
        info.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        info.setForeground(new Color(160, 215, 215));
        rightPanel.add(info);
        header.add(rightPanel, BorderLayout.EAST);
 
        return header;
    }
    
    private JPanel buildCenter() {
        JPanel p = new JPanel(new GridBagLayout());
        p.setBackground(FONDO);
        p.setBorder(new EmptyBorder(14, 16, 14, 16));
 
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill    = GridBagConstraints.BOTH;
        gbc.weighty = 1.0;
        gbc.gridy   = 0;
 
        gbc.gridx   = 0;
        gbc.weightx = 0.36;
        gbc.insets  = new Insets(0, 0, 0, 14);
        p.add(buildFormPanel(), gbc);
 
        gbc.gridx   = 1;
        gbc.weightx = 0.64;
        gbc.insets  = new Insets(0, 0, 0, 0);
        p.add(buildTablePanel(), gbc);
 
        return p;
    }
 
    private JPanel buildFormPanel() {
        JPanel card = card();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(new CompoundBorder(
            new LineBorder(BORDE, 1, true),
            new EmptyBorder(20, 20, 20, 20)
        ));
 
        lblTituloPanelForm = new JLabel("Nueva Cita");
        lblTituloPanelForm.setFont(new Font("Segoe UI", Font.BOLD, 15));
        lblTituloPanelForm.setForeground(TEAL_DARK);
        lblTituloPanelForm.setAlignmentX(LEFT_ALIGNMENT);
        card.add(lblTituloPanelForm);
 
        card.add(Box.createVerticalStrut(4));
        JSeparator sep = new JSeparator();
        sep.setForeground(BORDE);
        sep.setMaximumSize(new Dimension(Integer.MAX_VALUE, 1));
        sep.setAlignmentX(LEFT_ALIGNMENT);
        card.add(sep);
        card.add(Box.createVerticalStrut(16));
 
        txtPaciente     = input();
        txtDoctor       = input();
        txtEspecialidad = input();
        txtFecha        = input();
        txtHora         = input();
        txtNota         = input();
 
        String[] estados = {"Pendiente", "Confirmada", "En consulta", "Completada", "Cancelada"};
        cmbEstado = new JComboBox<>(estados);
        cmbEstado.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        cmbEstado.setMaximumSize(new Dimension(Integer.MAX_VALUE, 34));
        cmbEstado.setAlignmentX(LEFT_ALIGNMENT);
        cmbEstado.setBorder(new LineBorder(BORDE, 1, true));
        cmbEstado.setBackground(Color.WHITE);
 
        card.add(campo("Paciente *",          txtPaciente));
        card.add(Box.createVerticalStrut(10));
        card.add(campo("Médico tratante *",   txtDoctor));
        card.add(Box.createVerticalStrut(10));
        card.add(campo("Especialidad *",      txtEspecialidad));
        card.add(Box.createVerticalStrut(10));
 
        JPanel fechaHora = new JPanel(new GridLayout(1, 2, 10, 0));
        fechaHora.setOpaque(false);
        fechaHora.setAlignmentX(LEFT_ALIGNMENT);
        fechaHora.setMaximumSize(new Dimension(Integer.MAX_VALUE, 54));
        fechaHora.add(campo("Fecha (dd/mm/aaaa) *", txtFecha));
        fechaHora.add(campo("Hora (hh:mm) *",       txtHora));
        card.add(fechaHora);
        card.add(Box.createVerticalStrut(10));
 
        card.add(campoLabel("Estado"));
        card.add(Box.createVerticalStrut(5));
        card.add(cmbEstado);
        card.add(Box.createVerticalStrut(10));
 
        card.add(campo("Observaciones",       txtNota));
        card.add(Box.createVerticalStrut(20));
 
        return card;
    }
 
    private JPanel buildTablePanel() {
        JPanel card = card();
        card.setLayout(new BorderLayout(0, 12));
        card.setBorder(new CompoundBorder(
            new LineBorder(BORDE, 1, true),
            new EmptyBorder(20, 20, 20, 20)
        ));
 
        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setOpaque(false);
 
        JLabel heading = new JLabel("Citas Disponibles");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 15));
        heading.setForeground(TEAL_DARK);
        topBar.add(heading, BorderLayout.WEST);
        
        // Contador de citas en la parte superior
        lblTotalCitas = new JLabel("Total: 0 citas");
        lblTotalCitas.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        lblTotalCitas.setForeground(MUTED);
        topBar.add(lblTotalCitas, BorderLayout.EAST);
 
        card.add(topBar, BorderLayout.NORTH);
 
        String[] cols = {"#", "Paciente", "Médico", "Especialidad", "Fecha", "Hora", "Estado", "Observaciones"};
        tableModel = new DefaultTableModel(cols, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
 
        tablaCitas = new JTable(tableModel);
        tablaCitas.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        tablaCitas.setRowHeight(34);
        tablaCitas.setShowGrid(false);
        tablaCitas.setIntercellSpacing(new Dimension(0, 0));
        tablaCitas.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tablaCitas.setSelectionBackground(TEAL_LIGHT);
        tablaCitas.setSelectionForeground(TEXTO);
 
        JTableHeader th = tablaCitas.getTableHeader();
        th.setFont(new Font("Segoe UI", Font.BOLD, 11));
        th.setBackground(new Color(240, 245, 248));
        th.setForeground(MUTED);
        th.setBorder(new MatteBorder(0, 0, 1, 0, BORDE));
        th.setPreferredSize(new Dimension(0, 34));
        th.setReorderingAllowed(false);
 
        tablaCitas.getColumnModel().getColumn(0).setPreferredWidth(30);
        tablaCitas.getColumnModel().getColumn(0).setMaxWidth(40);
        tablaCitas.getColumnModel().getColumn(4).setPreferredWidth(95);
        tablaCitas.getColumnModel().getColumn(5).setPreferredWidth(60);
        tablaCitas.getColumnModel().getColumn(6).setPreferredWidth(90);
 
        tablaCitas.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object v, boolean sel, boolean foc, int r, int c) {
                super.getTableCellRendererComponent(t, v, sel, foc, r, c);
                setBorder(new EmptyBorder(0, 12, 0, 12));
                setBackground(sel ? TEAL_LIGHT : (r % 2 == 0 ? Color.WHITE : new Color(249, 251, 253)));
 
                if (!sel && c == 6 && v != null) {
                    switch (v.toString()) {
                        case "Confirmada"  -> { setForeground(new Color(10, 130, 80));  setFont(getFont().deriveFont(Font.BOLD)); }
                        case "Cancelada"   -> { setForeground(ROJO);                    setFont(getFont().deriveFont(Font.BOLD)); }
                        case "Completada"  -> { setForeground(MUTED);                   setFont(getFont().deriveFont(Font.PLAIN)); }
                        case "En consulta" -> { setForeground(AMARILLO);               setFont(getFont().deriveFont(Font.BOLD)); }
                        default            -> { setForeground(TEXTO);                   setFont(getFont().deriveFont(Font.PLAIN)); }
                    }
                } else {
                    setForeground(sel ? TEXTO : (c == 0 ? MUTED : TEXTO));
                    setFont(getFont().deriveFont(Font.PLAIN));
                }
                return this;
            }
        });
 
        JScrollPane scroll = new JScrollPane(tablaCitas);
        scroll.setBorder(new LineBorder(BORDE, 1));
        scroll.getViewport().setBackground(Color.WHITE);
        card.add(scroll, BorderLayout.CENTER);
 
        JLabel hint = new JLabel("  Seleccione una cita y use \"Cargar selección\" para editar, o \"Eliminar\" para quitarla.");
        hint.setFont(new Font("Segoe UI", Font.ITALIC, 11));
        hint.setForeground(MUTED);
        card.add(hint, BorderLayout.SOUTH);
 
        return card;
    }
    
    private JPanel buildBottomBar() {
        JPanel bottomBar = new JPanel();
        bottomBar.setBackground(new Color(30, 50, 75));
        bottomBar.setBorder(new EmptyBorder(12, 20, 12, 20));
        bottomBar.setLayout(new BorderLayout());
        
        // Panel izquierdo - Acciones de citas
        JPanel leftActions = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        leftActions.setOpaque(false);
        
        btnAgendar = crearBotonAccion("✚ Agendar Cita", VERDE);
        btnActualizar = crearBotonAccion("✎ Actualizar Cita", AMARILLO);
        btnEliminar = crearBotonAccion("✖ Eliminar", ROJO);
        btnCargarFila = crearBotonAccion("↺ Cargar selección", AZUL);
        btnLimpiar = crearBotonAccion("↻ Limpiar formulario", new Color(100, 110, 120));
        
        // Configurar estados iniciales
        btnActualizar.setEnabled(false);
        
        // Acciones
        btnAgendar.addActionListener(e -> agendarCita());
        btnActualizar.addActionListener(e -> actualizarCita());
        btnEliminar.addActionListener(e -> eliminarCita());
        btnCargarFila.addActionListener(e -> cargarFilaSeleccionada());
        btnLimpiar.addActionListener(e -> limpiarFormulario());
        
        leftActions.add(btnAgendar);
        leftActions.add(btnActualizar);
        leftActions.add(btnEliminar);
        leftActions.add(btnCargarFila);
        leftActions.add(btnLimpiar);
        
        // Panel derecho - Acciones del sistema
        JPanel rightActions = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        rightActions.setOpaque(false);
        
        btnListaCitas = crearBotonSistema("📋 Lista de Citas", TEAL);
        btnVerPacientes = crearBotonSistema("👥 Ver pacientes", new Color(70, 160, 100));
        btnVerDoctores = crearBotonSistema("👨‍⚕️ Ver doctores", new Color(50, 130, 170));
        btnVerEspecialidades = crearBotonSistema("📋 Especialidades", new Color(150, 110, 70));
        btnReportes = crearBotonSistema("📊 Reportes", MORADO);
        
        // Acciones del sistema
        btnListaCitas.addActionListener(e -> mostrarListaCitas());
        btnVerPacientes.addActionListener(e -> mostrarListaPacientes());
        btnVerDoctores.addActionListener(e -> mostrarListaDoctores());
        btnVerEspecialidades.addActionListener(e -> mostrarListaEspecialidades());
        btnReportes.addActionListener(e -> mostrarReportes());
        
        rightActions.add(btnListaCitas);
        rightActions.add(btnVerPacientes);
        rightActions.add(btnVerDoctores);
        rightActions.add(btnVerEspecialidades);
        rightActions.add(btnReportes);
        
        bottomBar.add(leftActions, BorderLayout.WEST);
        bottomBar.add(rightActions, BorderLayout.EAST);
        
        return bottomBar;
    }
    
    private JButton crearBotonAccion(String texto, Color colorFondo) {
        JButton btn = new JButton(texto);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 11));
        btn.setBackground(colorFondo);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(130, 34));
        
        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                btn.setBackground(colorFondo.darker());
            }
            public void mouseExited(MouseEvent e) {
                btn.setBackground(colorFondo);
            }
        });
        
        return btn;
    }
    
    private JButton crearBotonSistema(String texto, Color colorFondo) {
        JButton btn = new JButton(texto);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 11));
        btn.setBackground(colorFondo);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(135, 34));
        
        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                btn.setBackground(colorFondo.darker());
            }
            public void mouseExited(MouseEvent e) {
                btn.setBackground(colorFondo);
            }
        });
        
        return btn;
    }
    
    // Método para mostrar la lista de citas (la tabla actual)
    private void mostrarListaCitas() {
        JDialog dialog = new JDialog(this, "Lista Completa de Citas", true);
        dialog.setLayout(new BorderLayout());
        
        // Crear una copia de la tabla actual
        JTable tablaCopia = new JTable(tableModel);
        tablaCopia.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        tablaCopia.setRowHeight(30);
        tablaCopia.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        
        JScrollPane scroll = new JScrollPane(tablaCopia);
        scroll.setPreferredSize(new Dimension(900, 400));
        
        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton cerrar = new JButton("Cerrar");
        cerrar.setBackground(TEAL);
        cerrar.setForeground(Color.WHITE);
        cerrar.setFocusPainted(false);
        cerrar.addActionListener(e -> dialog.dispose());
        bottom.add(cerrar);
        
        dialog.add(scroll, BorderLayout.CENTER);
        dialog.add(bottom, BorderLayout.SOUTH);
        dialog.pack();
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }
    
    private void mostrarListaPacientes() {
        String[] columnas = {"ID", "Nombre", "Teléfono", "Email", "Última visita"};
        Object[][] datos = {
            {1, "María López", "311-555-1234", "maria@email.com", "15/04/2025"},
            {2, "Carlos Herrera", "311-555-5678", "carlos@email.com", "10/03/2025"},
            {3, "Ana Martínez", "311-555-9012", "ana@email.com", "05/04/2025"},
            {4, "Luis Gómez", "311-555-3456", "luis@email.com", "20/03/2025"},
            {5, "Sandra Ríos", "311-555-7890", "sandra@email.com", "01/04/2025"},
            {6, "Pedro Fernández", "311-555-2345", "pedro@email.com", "12/04/2025"},
            {7, "Laura Méndez", "311-555-6789", "laura@email.com", "08/04/2025"}
        };
        
        JTable table = new JTable(datos, columnas);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        table.setRowHeight(30);
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        
        JScrollPane scroll = new JScrollPane(table);
        scroll.setPreferredSize(new Dimension(600, 350));
        
        JDialog dialog = new JDialog(this, "Lista de Pacientes", true);
        dialog.setLayout(new BorderLayout());
        dialog.add(scroll, BorderLayout.CENTER);
        
        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton cerrar = new JButton("Cerrar");
        cerrar.setBackground(TEAL);
        cerrar.setForeground(Color.WHITE);
        cerrar.setFocusPainted(false);
        cerrar.addActionListener(e -> dialog.dispose());
        bottom.add(cerrar);
        dialog.add(bottom, BorderLayout.SOUTH);
        
        dialog.pack();
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }
    
    private void mostrarListaDoctores() {
        String[] columnas = {"ID", "Nombre", "Especialidad", "Consultorio", "Horario"};
        Object[][] datos = {
            {1, "Dr. Andrés Ruiz", "Cardiología", "101", "Lun-Vie 8:00-14:00"},
            {2, "Dra. Juliana Mora", "Medicina General", "102", "Lun-Vie 7:00-13:00"},
            {3, "Dr. Felipe Castro", "Pediatría", "103", "Mar-Sáb 9:00-15:00"},
            {4, "Dra. Patricia Reyes", "Ortopedia", "104", "Lun-Jue 8:00-16:00"},
            {5, "Dr. Ricardo Vega", "Neurología", "105", "Lun-Vie 10:00-18:00"},
            {6, "Dra. Carmen Soto", "Dermatología", "106", "Mar-Vie 8:00-14:00"}
        };
        
        JTable table = new JTable(datos, columnas);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        table.setRowHeight(30);
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        
        JScrollPane scroll = new JScrollPane(table);
        scroll.setPreferredSize(new Dimension(650, 350));
        
        JDialog dialog = new JDialog(this, "Lista de Doctores", true);
        dialog.setLayout(new BorderLayout());
        dialog.add(scroll, BorderLayout.CENTER);
        
        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton cerrar = new JButton("Cerrar");
        cerrar.setBackground(TEAL);
        cerrar.setForeground(Color.WHITE);
        cerrar.setFocusPainted(false);
        cerrar.addActionListener(e -> dialog.dispose());
        bottom.add(cerrar);
        dialog.add(bottom, BorderLayout.SOUTH);
        
        dialog.pack();
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }
    
    private void mostrarListaEspecialidades() {
        String[] columnas = {"Especialidad", "Cantidad de Doctores", "Citas este mes", "Consultorios"};
        Object[][] datos = {
            {"Cardiología", 2, 45, "101, 102"},
            {"Medicina General", 3, 120, "103, 104, 105"},
            {"Pediatría", 2, 68, "106, 107"},
            {"Ortopedia", 2, 52, "108, 109"},
            {"Neurología", 1, 28, "110"},
            {"Dermatología", 1, 35, "111"}
        };
        
        JTable table = new JTable(datos, columnas);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        table.setRowHeight(30);
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        
        JScrollPane scroll = new JScrollPane(table);
        scroll.setPreferredSize(new Dimension(550, 300));
        
        JDialog dialog = new JDialog(this, "Especialidades Médicas", true);
        dialog.setLayout(new BorderLayout());
        dialog.add(scroll, BorderLayout.CENTER);
        
        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton cerrar = new JButton("Cerrar");
        cerrar.setBackground(TEAL);
        cerrar.setForeground(Color.WHITE);
        cerrar.setFocusPainted(false);
        cerrar.addActionListener(e -> dialog.dispose());
        bottom.add(cerrar);
        dialog.add(bottom, BorderLayout.SOUTH);
        
        dialog.pack();
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }
    
    private void mostrarReportes() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));
        panel.setBackground(Color.WHITE);
        
        JLabel titulo = new JLabel("Reporte de Citas Médicas");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        titulo.setForeground(TEAL_DARK);
        titulo.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(titulo);
        panel.add(Box.createVerticalStrut(20));
        
        String[][] stats = {
            {"Total de citas", String.valueOf(tableModel.getRowCount())},
            {"Citas pendientes", contarCitasPorEstado("Pendiente")},
            {"Citas confirmadas", contarCitasPorEstado("Confirmada")},
            {"Citas en consulta", contarCitasPorEstado("En consulta")},
            {"Citas completadas", contarCitasPorEstado("Completada")},
            {"Citas canceladas", contarCitasPorEstado("Cancelada")}
        };
        
        JPanel statsPanel = new JPanel(new GridLayout(3, 2, 15, 15));
        statsPanel.setBackground(Color.WHITE);
        statsPanel.setBorder(new EmptyBorder(10, 30, 10, 30));
        
        for (String[] stat : stats) {
            JPanel card = new JPanel();
            card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
            card.setBackground(TEAL_LIGHT);
            card.setBorder(new CompoundBorder(
                new LineBorder(BORDE, 1, true),
                new EmptyBorder(15, 20, 15, 20)
            ));
            
            JLabel label = new JLabel(stat[0]);
            label.setFont(new Font("Segoe UI", Font.PLAIN, 12));
            label.setForeground(MUTED);
            label.setAlignmentX(Component.CENTER_ALIGNMENT);
            
            JLabel valor = new JLabel(stat[1]);
            valor.setFont(new Font("Segoe UI", Font.BOLD, 24));
            valor.setForeground(TEAL_DARK);
            valor.setAlignmentX(Component.CENTER_ALIGNMENT);
            
            card.add(label);
            card.add(Box.createVerticalStrut(5));
            card.add(valor);
            statsPanel.add(card);
        }
        
        panel.add(statsPanel);
        panel.add(Box.createVerticalStrut(20));
        
        JLabel info = new JLabel("Generado el: " + java.time.LocalDate.now().format(java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy")));
        info.setFont(new Font("Segoe UI", Font.ITALIC, 11));
        info.setForeground(MUTED);
        info.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(info);
        
        JDialog dialog = new JDialog(this, "Reportes CitaMed", true);
        dialog.add(panel);
        dialog.pack();
        dialog.setMinimumSize(new Dimension(500, 400));
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }
    
    private String contarCitasPorEstado(String estado) {
        int count = 0;
        for (int i = 0; i < tableModel.getRowCount(); i++) {
            if (tableModel.getValueAt(i, 6).toString().equals(estado)) {
                count++;
            }
        }
        return String.valueOf(count);
    }
 
    private void agendarCita() {
        if (!validarCamposObligatorios()) return;
 
        int siguiente = tableModel.getRowCount() + 1;
        tableModel.addRow(new Object[]{
            siguiente,
            txtPaciente.getText().trim(),
            txtDoctor.getText().trim(),
            txtEspecialidad.getText().trim(),
            txtFecha.getText().trim(),
            txtHora.getText().trim(),
            cmbEstado.getSelectedItem(),
            txtNota.getText().trim()
        });
 
        actualizarContador();
        limpiarFormulario();
        JOptionPane.showMessageDialog(this,
            "✓ Cita agendada exitosamente.",
            "Cita registrada", JOptionPane.INFORMATION_MESSAGE);
    }
 
    private void actualizarCita() {
        int fila = tablaCitas.getSelectedRow();
        if (fila < 0) {
            JOptionPane.showMessageDialog(this, "Seleccione una cita de la tabla.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (!validarCamposObligatorios()) return;
 
        tableModel.setValueAt(txtPaciente.getText().trim(),     fila, 1);
        tableModel.setValueAt(txtDoctor.getText().trim(),       fila, 2);
        tableModel.setValueAt(txtEspecialidad.getText().trim(), fila, 3);
        tableModel.setValueAt(txtFecha.getText().trim(),        fila, 4);
        tableModel.setValueAt(txtHora.getText().trim(),         fila, 5);
        tableModel.setValueAt(cmbEstado.getSelectedItem(),      fila, 6);
        tableModel.setValueAt(txtNota.getText().trim(),         fila, 7);
 
        limpiarFormulario();
        JOptionPane.showMessageDialog(this,
            "✓ Cita actualizada correctamente.",
            "Actualización exitosa", JOptionPane.INFORMATION_MESSAGE);
    }
 
    private void eliminarCita() {
        int fila = tablaCitas.getSelectedRow();
        if (fila < 0) {
            JOptionPane.showMessageDialog(this, "Seleccione una cita para eliminar.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
 
        String paciente = tableModel.getValueAt(fila, 1).toString();
        int confirm = JOptionPane.showConfirmDialog(this,
            "¿Eliminar la cita de " + paciente + "?\nEsta acción no se puede deshacer.",
            "Confirmar eliminación", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
 
        if (confirm == JOptionPane.YES_OPTION) {
            tableModel.removeRow(fila);
            renumerarFilas();
            actualizarContador();
            limpiarFormulario();
        }
    }
 
    private void cargarFilaSeleccionada() {
        int fila = tablaCitas.getSelectedRow();
        if (fila < 0) {
            JOptionPane.showMessageDialog(this, "Seleccione una cita de la tabla.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
 
        txtPaciente.setText(tableModel.getValueAt(fila, 1).toString());
        txtDoctor.setText(tableModel.getValueAt(fila, 2).toString());
        txtEspecialidad.setText(tableModel.getValueAt(fila, 3).toString());
        txtFecha.setText(tableModel.getValueAt(fila, 4).toString());
        txtHora.setText(tableModel.getValueAt(fila, 5).toString());
        cmbEstado.setSelectedItem(tableModel.getValueAt(fila, 6));
        txtNota.setText(tableModel.getValueAt(fila, 7).toString());
 
        lblTituloPanelForm.setText("✎ Editar Cita — Fila " + (fila + 1));
        btnAgendar.setEnabled(false);
        btnActualizar.setEnabled(true);
    }
 
    private void limpiarFormulario() {
        txtPaciente.setText("");
        txtDoctor.setText("");
        txtEspecialidad.setText("");
        txtFecha.setText("");
        txtHora.setText("");
        txtNota.setText("");
        cmbEstado.setSelectedIndex(0);
        lblTituloPanelForm.setText("Nueva Cita");
        btnAgendar.setEnabled(true);
        btnActualizar.setEnabled(false);
        tablaCitas.clearSelection();
    }
 
    private boolean validarCamposObligatorios() {
        if (txtPaciente.getText().trim().isEmpty()     ||
            txtDoctor.getText().trim().isEmpty()       ||
            txtEspecialidad.getText().trim().isEmpty() ||
            txtFecha.getText().trim().isEmpty()        ||
            txtHora.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Complete los campos obligatorios marcados con *.",
                "Campos incompletos", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        return true;
    }
 
    private void renumerarFilas() {
        for (int i = 0; i < tableModel.getRowCount(); i++) {
            tableModel.setValueAt(i + 1, i, 0);
        }
    }
 
    private void actualizarContador() {
        int total = tableModel.getRowCount();
        lblTotalCitas.setText("Total: " + total + " cita" + (total != 1 ? "s" : ""));
    }
 
    private void cargarDatosDemo() {
        Object[][] demo = {
            {1, "María López",    "Dr. Andrés Ruiz",    "Cardiología",    "15/04/2025", "08:30", "Confirmada",  "Control mensual"},
            {2, "Carlos Herrera", "Dra. Juliana Mora",  "Medicina General","16/04/2025", "10:00", "Pendiente",   ""},
            {3, "Ana Martínez",   "Dr. Felipe Castro",  "Pediatría",      "16/04/2025", "11:30", "En consulta", "Primer control"},
            {4, "Luis Gómez",     "Dra. Patricia Reyes","Ortopedia",      "17/04/2025", "09:00", "Confirmada",  "Post operatorio"},
            {5, "Sandra Ríos",    "Dr. Andrés Ruiz",    "Cardiología",    "18/04/2025", "14:00", "Cancelada",   "Reagendar"},
        };
        for (Object[] fila : demo) tableModel.addRow(fila);
        actualizarContador();
    }
 
    private JPanel card() {
        JPanel p = new JPanel();
        p.setBackground(Color.WHITE);
        return p;
    }
 
    private JTextField input() {
        JTextField tf = new JTextField();
        tf.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        tf.setBorder(new CompoundBorder(
            new LineBorder(BORDE, 1, true),
            new EmptyBorder(6, 10, 6, 10)
        ));
        tf.setMaximumSize(new Dimension(Integer.MAX_VALUE, 34));
        return tf;
    }
 
    private JLabel campoLabel(String texto) {
        JLabel lbl = new JLabel(texto);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 11));
        lbl.setForeground(new Color(70, 90, 120));
        lbl.setAlignmentX(LEFT_ALIGNMENT);
        return lbl;
    }
 
    private JPanel campo(String etiqueta, JTextField tf) {
        JPanel p = new JPanel();
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        p.setOpaque(false);
        p.setAlignmentX(LEFT_ALIGNMENT);
        p.add(campoLabel(etiqueta));
        p.add(Box.createVerticalStrut(4));
        tf.setAlignmentX(LEFT_ALIGNMENT);
        p.add(tf);
        return p;
    }
}
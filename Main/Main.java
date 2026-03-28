package Main;

import javax.swing.UIManager;

import Main.Views.Cita_Vistas;

public class Main {
    public static void main(String[] args) {
        try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); } catch (Exception ignored) {}
        java.awt.EventQueue.invokeLater(() -> new Cita_Vistas().setVisible(true));
    }
}

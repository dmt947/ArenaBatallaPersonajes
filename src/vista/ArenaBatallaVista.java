package vista;

import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.io.File;
import java.util.List;
import modelo.PersonajeBase;

public class ArenaBatallaVista extends JFrame {

    private DefaultTableModel modeloTabla;
    private JTable tablaPersonajes;
    private JLabel lblPreviewAvatar;

    public String abrirSelectorImagen() {
        JFileChooser chooser = new JFileChooser();
        chooser.setFileFilter(new FileNameExtensionFilter("Imágenes (PNG, JPG)", "png", "jpg", "jpeg"));
        if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            File archivo = chooser.getSelectedFile();
            mostrarAvatarEnLabel(lblPreviewAvatar, archivo.getAbsolutePath());
            return archivo.getAbsolutePath();
        }
        return null;
    }

    public void mostrarAvatarEnLabel(JLabel destino, String rutaImagen) {
        ImageIcon icono = new ImageIcon(rutaImagen);
        Image escalada = icono.getImage().getScaledInstance(120, 120, Image.SCALE_SMOOTH);
        destino.setIcon(new ImageIcon(escalada));
    }
    // Validación preventiva en Vista (Tema 4.2.2)

    public void restringirSoloNumeros(JTextField campo) {
        campo.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                if (!Character.isDigit(e.getKeyChar())) {
                    e.consume();
                }
            }
        });
    }
    // Despliegue de resultados por Modelo (Tema 4.3)

    public void refrescarTabla(List<PersonajeBase> lista) {
        modeloTabla.setRowCount(0);
        for (PersonajeBase p : lista) {
            Object[] fila = {
                p.getId(),
                p.getNombre(),
                p.getVida(),
                p.getVidaMaxima(),
                p.getFuerza(),
                p.getPoder(),
                p.getDefensa(),
                p.getArma(),
                p.getRutaImagen()
            };
            modeloTabla.addRow(fila);
        }
    }

    public void setControlador(ActionListener listener) {
        // TODO: Registrar 'listener' en todos los botones (Guardar, Actualizar, Eliminar, Subir Avatar, Atacar, Especial)
 }
}

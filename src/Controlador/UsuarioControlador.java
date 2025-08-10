package Controlador;

import modelo.Usuario;
import modelo.UsuarioDAO;
import Vista.UsuarioVista;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class UsuarioControlador implements ActionListener {
    private UsuarioVista vista;
    private UsuarioDAO modelo;
    private boolean esComun = true; // Por defecto, comienza como usuario común

    public UsuarioControlador(UsuarioVista vista, UsuarioDAO modelo) {
        this.vista = vista;
        this.modelo = modelo;

        // Agregar listeners a todos los botones
        this.vista.btnAgregar.addActionListener(this);
        this.vista.btnActualizar.addActionListener(this);
        this.vista.btnEliminar.addActionListener(this);
        this.vista.btnListar.addActionListener(this);
        this.vista.btnComun.addActionListener(this);
        this.vista.btnAdmin.addActionListener(this);

        actualizarEstadoComponentes();
        listar();
    }

    private void listar() {
        List<Usuario> usuarios = modelo.listar();
        DefaultTableModel modeloTabla = new DefaultTableModel(new Object[]{"ID", "Nombre", "Correo"}, 0);
        for (Usuario usuario : usuarios) {
            modeloTabla.addRow(new Object[]{usuario.getId(), usuario.getNombre(), usuario.getCorreo()});
        }
        vista.tablaUsuarios.setModel(modeloTabla);
    }

    private void actualizarEstadoComponentes() {
        if (esComun) {
            vista.txtID.setEnabled(false); // Deshabilita el campo ID
            vista.btnEliminar.setEnabled(false); // Deshabilita el botón de eliminar
        } else {
            vista.txtID.setEnabled(true); // Habilita el campo ID
            vista.btnEliminar.setEnabled(true); // Habilita el botón de eliminar
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == vista.btnComun) {
            esComun = true;
            JOptionPane.showMessageDialog(vista, "Modo Comun activado.");
            actualizarEstadoComponentes();
        } else if (e.getSource() == vista.btnAdmin) {
            esComun = false;
            JOptionPane.showMessageDialog(vista, "Modo Admin activado.");
            actualizarEstadoComponentes();
        } else if (e.getSource() == vista.btnAgregar) {
            Usuario usuario = new Usuario();
            usuario.setNombre(vista.txtNombre.getText());
            usuario.setCorreo(vista.txtCorreo.getText());
            if (modelo.agregar(usuario)) {
                JOptionPane.showMessageDialog(vista, "Usuario agregado");
                listar();
            }
        } else if (e.getSource() == vista.btnActualizar) {
            Usuario usuario = new Usuario();
            usuario.setId(Integer.parseInt(vista.txtID.getText()));
            usuario.setNombre(vista.txtNombre.getText());
            usuario.setCorreo(vista.txtCorreo.getText());
            if (modelo.actualizar(usuario)) {
                JOptionPane.showMessageDialog(vista, "Usuario actualizado");
                listar();
            }
        } else if (e.getSource() == vista.btnEliminar) {
            if (!esComun) { // Verifica si es modo admin antes de eliminar
                int id = Integer.parseInt(vista.txtID.getText());
                if (modelo.eliminar(id)) {
                    JOptionPane.showMessageDialog(vista, "Usuario eliminado");
                    listar();
                }
            } else {
                JOptionPane.showMessageDialog(vista, "No tienes permisos para eliminar usuarios.");
            }
        } else if (e.getSource() == vista.btnListar) {
            listar();
        }
    }
}

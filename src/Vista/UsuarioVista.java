package Vista;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;

public class UsuarioVista extends JFrame {

    public JTable tablaUsuarios;
    public JTextField txtNombre, txtCorreo, txtID;
    public JButton btnAgregar, btnActualizar, btnEliminar, btnListar, btnComun, btnAdmin;

    public UsuarioVista() {
        setTitle("CRUD Usuarios");
        setSize(600, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new BorderLayout());

        // Tabla
        tablaUsuarios = new JTable();
        panel.add(new JScrollPane(tablaUsuarios), BorderLayout.CENTER);

        // Panel de formulario
        JPanel formPanel = new JPanel(new GridLayout(5, 2, 5, 3));

        formPanel.add(new JLabel("ID: "));
        txtID = new JTextField();
        txtID.setEditable(false);
        formPanel.add(txtID);

        formPanel.add(new JLabel("Nombre: "));
        txtNombre = new JTextField();
        formPanel.add(txtNombre);

        formPanel.add(new JLabel("Correo: "));
        txtCorreo = new JTextField();
        formPanel.add(txtCorreo);

        btnAgregar = new JButton("Agregar");
        btnActualizar = new JButton("Actualizar");
        btnEliminar = new JButton("Eliminar");
        btnListar = new JButton("Listar");

        formPanel.add(btnAgregar);
        formPanel.add(btnActualizar);
        formPanel.add(btnEliminar);
        formPanel.add(btnListar);

        panel.add(formPanel, BorderLayout.NORTH);

        // Panel adicional para botones de roles
        JPanel rolePanel = new JPanel(new GridLayout(1, 2, 5, 3));
        btnComun = new JButton("Comun?");
        btnAdmin = new JButton("ADMIN?");
        rolePanel.add(btnComun);
        rolePanel.add(btnAdmin);

        panel.add(rolePanel, BorderLayout.SOUTH); // Añadir el rolePanel al diseño principal

        add(panel);
    }
}

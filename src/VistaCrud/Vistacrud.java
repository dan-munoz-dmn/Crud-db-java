package VistaCrud;

import Controlador.UsuarioControlador;
import modelo.Conexion;
import modelo.UsuarioDAO;
import Vista.UsuarioVista;

import java.sql.Connection;

public class Vistacrud {
    public static void main(String[] args) {
        UsuarioVista vista = new UsuarioVista();
        Conexion conexion = new Conexion();
        Connection conn = conexion.conectar();

        if (conn != null) {
            System.out.println("Conexión a MySQL establecida correctamente.");
            UsuarioDAO modelo = new UsuarioDAO(conn);
            new UsuarioControlador(vista, modelo);
            vista.setVisible(true);
        } else {
            System.out.println("No se pudo establecer la conexión.");
        }
    }
}

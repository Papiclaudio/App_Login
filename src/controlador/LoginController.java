/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;
import modelo.Usuario;
import modelo.UsuarioDAO;
import vista.FrmLogin;
import vista.FrmBienvenida;
import javax.swing.JOptionPane;
/**
 *
 * @author papic
 */
public class LoginController {
  private UsuarioDAO dao = new UsuarioDAO();

    public void procesarLogin(
            String usuario,
            String contrasena,
            FrmLogin vista
    ) {

        // VALIDAR CAMPOS
        if (usuario.isEmpty() || contrasena.isEmpty()) {

            JOptionPane.showMessageDialog(
                    vista,
                    "Por favor ingresa usuario y contraseña.",
                    "Campos vacíos",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        // LOGIN
        Usuario u = dao.login(usuario, contrasena);

        // RESULTADO
        if (u != null) {

            FrmBienvenida bienvenida = new FrmBienvenida(u);

            bienvenida.setVisible(true);

            vista.dispose();

        } else {

            JOptionPane.showMessageDialog(
                    vista,
                    "Usuario o contraseña incorrectos.",
                    "Error de acceso",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}
 


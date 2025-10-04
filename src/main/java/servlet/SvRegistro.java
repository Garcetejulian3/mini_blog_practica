package servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import logica.Controladora;
import logica.Usuario;

@WebServlet(name = "SvRegistro", urlPatterns = {"/SvRegistro"})
public class SvRegistro extends HttpServlet {

    Controladora control = new Controladora();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String usuario = request.getParameter("usuario");
        String email = request.getParameter("email");
        String contrasenia = request.getParameter("contrasenia");
    
        // Crear objeto Usuario y guardar en BD
        Usuario usu = new Usuario();
        usu.setNombre(usuario);
        usu.setEmail(email);
        usu.setContrasena(contrasenia);

        control.crearUsuario(usu);

        // Redirigir al login
        response.sendRedirect("login.jsp");
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.sendRedirect("registro.jsp");
    }

    @Override
    public String getServletInfo() {
        return "Servlet para registrar usuarios con subida de foto de perfil persistente";
    }
}

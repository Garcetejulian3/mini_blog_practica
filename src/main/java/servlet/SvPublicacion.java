package servlet;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import logica.Controladora;
import logica.Publicacion;
import logica.Usuario;

@WebServlet(name = "SvPublicacion", urlPatterns = {"/SvPublicacion"})
public class SvPublicacion extends HttpServlet {

    Controladora control = new Controladora();

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");

    }
// --------------------- metodos ----------------------------------

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.sendRedirect("crear_publicacion.jsp");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // obtengo los datos del formulario
        String titulo_publi = request.getParameter("titulo");
        String tema_publi = request.getParameter("tema");
        String contenido_publi = request.getParameter("contenido");
        
        //  Recuperar el usuario logueado desde la sesión para asignarle el usuario a la publicacion 
        HttpSession sesion = request.getSession(false);
        Usuario usuLogueado = (Usuario) sesion.getAttribute("usulogeado");

        if (usuLogueado == null) {
            // Si no hay usuario logueado, lo mando al login
            response.sendRedirect("login.jsp");
            return;
        }
        // creo el objeto publicacion
        Publicacion publi = new Publicacion();
        publi.setTitulo(titulo_publi);
        publi.setTema(tema_publi);
        publi.setContenido(contenido_publi);
        publi.setUsuario(usuLogueado);
        // fecha no hace falta porque se crea automaticamente
        control.crearPublicacion(publi);
        //Redirigir a una página (ej: lista de publicaciones)
        response.sendRedirect("SvPublicaciones");

    }

    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}

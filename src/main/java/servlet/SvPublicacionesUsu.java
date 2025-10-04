package servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import logica.Controladora;
import logica.Publicacion;
import logica.Usuario;

@WebServlet(name = "SvPublicacionesUsu", urlPatterns = {"/SvPublicacionesUsu"})
public class SvPublicacionesUsu extends HttpServlet {

    Controladora control = new Controladora();

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

    }

//------------------ metodos--------------------------------
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // traigo al usuario de la sesion 
        HttpSession sesion = request.getSession(false);
        Usuario usuLogueado = (Usuario) sesion.getAttribute("usulogeado");
        // Recargar el usuario desde la BD para traer todas sus publicaciones
        Usuario usuConPublicaciones = control.traerUsuarioConPublicaciones(usuLogueado.getId());

        // creo una lista con las publicaciones del usuario con su metodo geters
        List<Publicacion> listaPublicaciones = usuConPublicaciones.getPublicaciones();
        System.out.println("Cantidad de publicaciones: " + listaPublicaciones.size());

        // guardo en la request para pasarle al jsp 
        request.setAttribute("listaPublicaciones", listaPublicaciones);
        // redirijp al jsp donde voy a mostrarlos 
        request.getRequestDispatcher("perfil.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}


package servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Date;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import logica.Comentario;
import logica.Controladora;
import logica.Usuario;


@WebServlet(name = "SvComentario", urlPatterns = {"/SvComentario"})
public class SvComentario extends HttpServlet {
    Controladora control = new Controladora();

   
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        
    }

// ---------------- metodos ------------------------    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int idPublicacion = Integer.parseInt(request.getParameter("idPublicacion"));
        String contenido = request.getParameter("contenido");
        
        // Obtener usuario de la sesión (si tenés login)
        Usuario usuario = (Usuario) request.getSession().getAttribute("usulogeado");

        // Crear comentario
        Comentario nuevoComent = new Comentario();
        nuevoComent.setContenido(contenido);
        nuevoComent.setFecha_creacion(new Date());
        nuevoComent.setUsuario(usuario);

        // Guardar comentario en la publicación
        control.agregarComentario(idPublicacion, nuevoComent);

        // Redirigir nuevamente al detalle de la publicación
        response.sendRedirect("SvVerPublicacion?id=" + idPublicacion);
    }

    
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}

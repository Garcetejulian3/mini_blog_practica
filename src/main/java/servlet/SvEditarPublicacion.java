package servlet;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import logica.Controladora;
import logica.Publicacion;

@WebServlet(name = "SvEditarPublicacion", urlPatterns = {"/SvEditarPublicacion"})
public class SvEditarPublicacion extends HttpServlet {

    Controladora control = new Controladora();

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");

    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // obtengo la id 
        int id = Integer.parseInt(request.getParameter("id"));
        // traigo la publicacion desde la base de datos 
        Publicacion publiEditar = control.traerPublicacion(id);
        // seteo la publicación como atributo en la request
        request.setAttribute("publicacion", publiEditar);

        // redirijo al JSP que tiene el formulario de edición
        request.getRequestDispatcher("editarPublicacion.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // obtengo los datos del formulario
        String titulo_publi = request.getParameter("titulo");
        String tema_publi = request.getParameter("tema");
        String contenido_publi = request.getParameter("contenido");
        // obtengo la id 
        int id = Integer.parseInt(request.getParameter("id"));
        // traigo la publicacion desde la base de datos 
        Publicacion publiEditar = control.traerPublicacion(id);
        publiEditar.setTitulo(titulo_publi);
        publiEditar.setTema(tema_publi);
        publiEditar.setContenido(contenido_publi);
        control.editarPublicacion(publiEditar);
        // redirigir al perfil del usuario después de guardar
        response.sendRedirect("SvPublicacionesUsu");
    }

    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}

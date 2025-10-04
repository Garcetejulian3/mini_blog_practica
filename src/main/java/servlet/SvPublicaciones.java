package servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import logica.Controladora;
import logica.Publicacion;

@WebServlet(name = "SvPublicaciones", urlPatterns = {"/SvPublicaciones"})
public class SvPublicaciones extends HttpServlet {

    Controladora control = new Controladora();

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

    }

// ---------------------- metodos ------------------------------
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // creo una lista con todas la publicaciones de la base de datos
        List<Publicacion> listaPublicaciones = control.traerPublicaciones();
        System.out.println("Cantidad de publicaciones: " + listaPublicaciones.size());
        
        // guardo en la request para pasarle al jsp 
        request.setAttribute("listaPublicaciones", listaPublicaciones);
        // redirijp al jsp donde voy a mostrarlos 
        request.getRequestDispatcher("index.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}

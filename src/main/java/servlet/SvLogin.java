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
import logica.Usuario;

@WebServlet(name = "SvLogin", urlPatterns = {"/SvLogin"})
public class SvLogin extends HttpServlet {

    Controladora control = new Controladora();

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");

    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String usuarionombre = request.getParameter("usuario");
        String contrasenia = request.getParameter("contrasenia");
        // ahora recibimos el objeto en vez de un booleano y llamo a la controladora de la logica y compruebo 
        Usuario usu = control.comprobarUsuario(usuarionombre,contrasenia);
        // comprobado el usuario 
        if(usu !=null){
            HttpSession misesion = request.getSession(true);
            // guardo en la sesion al objeto usu entero con sus atributos
            misesion.setAttribute("usulogeado", usu);
            response.sendRedirect("SvPublicaciones");
        }else{
            response.sendRedirect("login_error.jsp");
        }

    }

    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}

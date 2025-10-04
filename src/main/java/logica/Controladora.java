package logica;

import java.util.List;
import persistencia.ControladoraPersistencia;

public class Controladora {

    ControladoraPersistencia controlPersis = new ControladoraPersistencia();

    public void crearUsuario(Usuario usu) {
        controlPersis.creatUsuario(usu);
    }

    public Usuario comprobarUsuario(String usuarionombre, String contrasenia) {
    List<Usuario> listaUsuarios = controlPersis.traerUsuarios();

    for (Usuario u : listaUsuarios) {
        if (u != null 
            && u.getNombre() != null 
            && u.getContrasena() != null 
            && u.getNombre().equals(usuarionombre) 
            && u.getContrasena().equals(contrasenia)) {
            
            return u; // devuelvo el usuario encontrado
        }
    }
    return null; // si no encontró coincidencia
}


    public void crearPublicacion(Publicacion publi) {
        controlPersis.crearPublicacion(publi);
    }

    public List<Publicacion> traerPublicaciones() {
        return controlPersis.traerPublicaciones();
    }

    public Publicacion traerPublicacion(int idPubli) {
        return controlPersis.traerPublicacion(idPubli);
    }

    public void agregarComentario(int idPublicacion, Comentario nuevoComent) {
        controlPersis.agregarComentario(idPublicacion,nuevoComent);
    }

    public Usuario traerUsuarioConPublicaciones(int id) {
        return controlPersis.traerUsuarioConPublicaciones(id);
    }

    public void eliminarPubli(int id) {
        controlPersis.eliminarPubli(id);
    }

    public void editarPublicacion(Publicacion publiEditar) {
        controlPersis.editarPublicacion(publiEditar);
    }

    

    
}

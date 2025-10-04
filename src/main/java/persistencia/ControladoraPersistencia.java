package persistencia;

import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import logica.Comentario;
import logica.Publicacion;
import logica.Usuario;
import persistencia.exceptions.NonexistentEntityException;

public class ControladoraPersistencia {

    ComentarioJpaController comentarioJPA = new ComentarioJpaController();
    PublicacionJpaController publiJPA = new PublicacionJpaController();
    UsuarioJpaController usuJPA = new UsuarioJpaController();

    public void creatUsuario(Usuario usu) {
        usuJPA.create(usu);
    }

    public List<Usuario> traerUsuarios() {
        return usuJPA.findUsuarioEntities();
    }

    public void crearPublicacion(Publicacion publi) {
        publiJPA.create(publi);
    }

    public List<Publicacion> traerPublicaciones() {
        return publiJPA.findPublicacionEntities();
    }

    public Publicacion traerPublicacion(int idPubli) {
        return publiJPA.findPublicacion(idPubli);
    }

    public void agregarComentario(int idPublicacion, Comentario nuevoComent) {
       // 1. Buscar la publicación a la que pertenece el comentario
        Publicacion publi = publiJPA.findPublicacion(idPublicacion);
        // 2. Vincular el comentario con la publicación
        nuevoComent.setPublicacion(publi);
        // 3. Agregar el comentario a la lista de comentarios de la publicación
        publi.getComentarios().add(nuevoComent);

        // 4. Guardar el comentario en la DB
        comentarioJPA.create(nuevoComent); 
    }

    public Usuario traerUsuarioConPublicaciones(int id) {
        return usuJPA.findUsuario(id);
    }

    public void eliminarPubli(int id) {
        try {
            publiJPA.destroy(id);
        } catch (NonexistentEntityException ex) {
            Logger.getLogger(ControladoraPersistencia.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public void editarPublicacion(Publicacion publiEditar) {
        try {
            publiJPA.edit(publiEditar);
        } catch (Exception ex) {
            Logger.getLogger(ControladoraPersistencia.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}
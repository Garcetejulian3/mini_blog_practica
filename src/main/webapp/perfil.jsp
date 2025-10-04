<%@page import="java.util.ArrayList"%>
<%@page import="logica.Publicacion"%>
<%@page import="logica.Usuario"%>
<%@page import="java.util.List"%>
<%@page import="java.text.SimpleDateFormat"%>
<%@ include file="componentes/header.jsp" %>
<%@ include file="componentes/body_primera_parte.jsp" %>

<%    // Obtener el usuario logueado de la sesión
    Usuario usuLogueado = (Usuario) session.getAttribute("usulogeado");
    if (usuLogueado == null) {
        response.sendRedirect("login.jsp");
        return;
    }

    List<Publicacion> listaPublicaciones = (List<Publicacion>) request.getAttribute("listaPublicaciones");
    if (listaPublicaciones == null) {
        listaPublicaciones = new ArrayList<>();
    }

    SimpleDateFormat sdf = new SimpleDateFormat("dd-MMM-yyyy");
%>

<!-- Usuario Info Start -->
<div class="container bg-light py-5 mb-5">
    <div class="row align-items-center">
        <div class="col-md-3 text-center">
            <img src="img/user.jpg " 
                 class="img-fluid rounded-circle mb-3" alt="Foto de perfil" style="width:150px; height:150px; object-fit:cover;">
        </div>
        <div class="col-md-9">
            <h2 class="font-weight-bold"><%= usuLogueado.getNombre()%></h2>
            <p class="mb-1"><i class="fa fa-envelope"></i> <%= usuLogueado.getEmail()%></p>
            <p class="mb-1"><i class="fa fa-pencil-alt"></i> Publicaciones: <%= listaPublicaciones.size()%></p>
        </div>
    </div>
</div>
<!-- Usuario Info End -->

<!-- Blog List Start -->
<div class="container bg-white pt-5">
    <%
        if (listaPublicaciones.isEmpty()) {
    %>
    <div class="row px-3 pb-5">
        <div class="col-12 text-center">
            <h3>No hay publicaciones aún</h3>
        </div>
    </div>
    <%
    } else {
        for (Publicacion publi : listaPublicaciones) {
    %>
    <div class="row blog-item px-3 pb-5">
        <div class="col-md-5">
            <img class="img-fluid mb-4 mb-md-0" src="img/blog-1.jpg" alt="Image">
        </div>
        <div class="col-md-7">
            <h3 class="mt-md-4 px-md-3 mb-2 py-2 bg-white font-weight-bold"><%= publi.getTitulo()%></h3>
            <div class="d-flex mb-3">
                <small class="mr-2 text-muted"><i class="fa fa-calendar-alt"></i> <%= sdf.format(publi.getFecha_creacion())%></small>
                <small class="mr-2 text-muted"><i class="fa fa-folder"></i> <%= publi.getTema()%></small>
                <small class="mr-2 text-muted"><i class="fa fa-comments"></i> <%= publi.getComentarios().size()%> Comments</small>
                <small class="mr-2 text-muted"><i class="fa fa-user"></i> <%= publi.getUsuario().getNombre()%></small>
            </div>
            <p>
                <%= publi.getContenido()%>
            </p>
            <a class="btn btn p-0" href="SvVerPublicacion?id=<%= publi.getId()%>">
                Leer más <i class="fa fa-angle-right"></i>
            </a>
            <!-- Botón Editar -->
            <form action="SvEditarPublicacion" method="GET" style="display:inline-block; margin-left:10px;">
                <input type="hidden" name="id" value="<%= publi.getId()%>">
                <button type="submit" class="btn btn-warning btn-sm">
                    <i class="fa fa-edit"></i> Editar
                </button>
            </form>

            <!-- Botón Eliminar -->
            <form action="SvEliminarPublicacion" method="post" style="display:inline-block; margin-left:5px;"
                  onsubmit="return confirm('¿Seguro que deseas eliminar esta publicación?');">
                <input type="hidden" name="id" value="<%= publi.getId()%>">
                <button type="submit" class="btn btn-danger btn-sm">
                    <i class="fa fa-trash"></i> Eliminar
                </button>
            </form>
        </div>
    </div>
    <%
            }
        }
    %>
</div>
<!-- Blog List End -->

<%@ include file="componentes/body_final.jsp" %>

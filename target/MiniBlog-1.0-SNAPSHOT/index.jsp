<%@page import="logica.Publicacion"%>
<%@page import="java.util.List"%>
<%@page import="java.util.ArrayList"%>
<%@page import="java.text.SimpleDateFormat"%>
<%@ include file="componentes/header.jsp" %>
<%@ include file="componentes/body_primera_parte.jsp" %>

<div class="container bg-white pt-5">
    <%        List<Publicacion> listaPublicaciones = (List<Publicacion>) request.getAttribute("listaPublicaciones");
        if (listaPublicaciones == null) {
            listaPublicaciones = new ArrayList<>();
        }

        SimpleDateFormat sdf = new SimpleDateFormat("dd-MMM-yyyy");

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
        </div>
    </div>
    <%
            }
        }
    %>
</div>

<%@ include file="componentes/body_final.jsp" %>

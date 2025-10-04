<%@page import="logica.Comentario"%>
<%@page import="java.text.SimpleDateFormat"%>
<%@page import="logica.Publicacion"%>
<%@page import="java.util.List"%>
<%@ include file="componentes/header.jsp" %>
<%@ include file="componentes/body_primera_parte.jsp" %>

<%  
    Publicacion publi = (Publicacion) request.getAttribute("publicacion");
    SimpleDateFormat sdf = new SimpleDateFormat("dd-MMM-yyyy");
%>

<div class="container py-5 px-2 bg-white">
    <!-- Publicación -->
    <div class="row px-4 mb-5">
        <div class="col-12">
            <h2 class="mb-3 font-weight-bold"><%= publi.getTitulo() %></h2>
            <div class="d-flex mb-3">
                <p class="mr-3 text-muted"><i class="fa fa-calendar-alt"></i> <%= sdf.format(publi.getFecha_creacion()) %></p>
                <p class="mr-3 text-muted"><i class="fa fa-folder"></i> <%= publi.getTema() %></p>
                <p class="mr-3 text-muted"><i class="fa fa-comments"></i> <%= publi.getComentarios().size() %> Comments</p>
            </div>
            <p><%= publi.getContenido() %></p>
        </div>
    </div>

    <!-- Comentarios -->
    <div class="row mb-5">
        <div class="col-12">
            <h3 class="mb-4 font-weight-bold"><%= publi.getComentarios().size() %> Comentarios</h3>
            <% for (Comentario com : publi.getComentarios()) { %>
                <div class="media mb-4">
                    <div class="media-body">
                        <h4>
                            <%= com.getUsuario().getNombre() %> 
                            <small><i><%= sdf.format(com.getFecha_creacion()) %></i></small>
                        </h4>
                        <p><%= com.getContenido() %></p>
                    </div>
                </div>
            <% } %>
        </div>
    </div>

    <!-- Form para agregar comentario -->
    <div class="row mb-5">
        <div class="col-12">
            <h3 class="mb-4 font-weight-bold">Leave a comment</h3>
            <form action="SvComentario" method="POST">
                <!-- ID de la publicación -->
                <input type="hidden" name="idPublicacion" value="<%= publi.getId() %>">
                <!-- Contenido del comentario -->
                <div class="form-group">
                    <label for="message">Message *</label>
                    <textarea id="message" name="contenido" cols="30" rows="5" class="form-control"></textarea>
                </div>
                <div class="form-group">
                    <input type="submit" value="Guardar comentario" class="btn btn-primary">
                </div>
            </form>
        </div>
    </div>
</div>

<%@ include file="componentes/body_final.jsp" %>

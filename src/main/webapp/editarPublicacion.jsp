<%@ include file="componentes/header.jsp" %>
<%@ include file="componentes/body_primera_parte.jsp" %>


<%@page import="logica.Publicacion"%>
<%    Publicacion publi = (Publicacion) request.getAttribute("publicacion");
%>
<!-- Publicación Start -->
<div class="container bg-white pt-5">
    <div class="col-md-12 pb-5">
        <div class="contact-form">
            <div id="success"></div>
            <form   method="POST" action="SvEditarPublicacion">
                <input type="hidden" name="id" value="<%=publi.getId()%>">

                <div class="control-group">
                    <input type="text" class="form-control" name="titulo" placeholder="Título de la publicación" value="<%=publi.getTitulo()%>" required="required" data-validation-required-message="Ingrese el título" />
                    <p class="help-block text-danger"></p>
                </div>

                <div class="control-group">
                    <input type="text" class="form-control" name="tema" placeholder="Tema de la publicación" value="<%=publi.getTema()%>" required="required" data-validation-required-message="Ingrese el tema" />
                    <p class="help-block text-danger"></p>
                </div>

                <div class="control-group">
                    <label class="d-block font-weight-bold mb-2">Contenido de la publicación</label>
                    <textarea name="contenido" id="editor" class="form-control" rows="8" 
                              placeholder="Escribe tu contenido aquí..." 
                              data-validation-required-message="Ingrese el contenido"><%=publi.getContenido()%></textarea>
                    <p class="help-block text-danger"></p>
                    <script>
                        ClassicEditor
                                .create(document.querySelector('#editor'))
                                .catch(error => {
                                    console.error(error);
                                });
                    </script>
                </div>

                <div>
                    <button class="btn btn-primary" type="submit" id="sendMessageButton">Guardar cambios</button>
                </div>

            </form>
        </div>
    </div>
</div>
<!-- Publicación End -->

<%@ include file="componentes/body_final.jsp" %>

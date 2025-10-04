<%@page import="logica.Usuario"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>



<%@ page import="javax.servlet.http.HttpSession" %>
<%
    HttpSession sesion = request.getSession(false); // No crea sesión si no existe
    Object usuario = (sesion != null) ? sesion.getAttribute("usulogeado") : null;

    // Si no hay usuario logueado, redirige al login
    if (usuario == null) {
        response.sendRedirect("login.jsp");
        return; // Detiene la ejecución del JSP
    }
%>
<body>
    <% Usuario usu = (Usuario) session.getAttribute("usulogeado"); %>
    <div class="wrapper">


        <!-- Navbar Start -->
        <div class="container p-0">
            <nav class="navbar navbar-expand-lg bg-secondary navbar-dark">
                <a href="" class="navbar-brand d-block d-lg-none">Navigation</a>
                <button type="button" class="navbar-toggler" data-toggle="collapse" data-target="#navbarCollapse">
                    <span class="navbar-toggler-icon"></span>
                </button>
                <div class="collapse navbar-collapse justify-content-between" id="navbarCollapse">
                    <div class="navbar-nav m-auto">
                        <a href="SvPublicaciones" class="nav-item nav-link active">Home</a>
                        <a href="crear_publicacion.jsp" class="nav-item nav-link active">Crear Publicacion</a>

                        <%
                            if (usu == null) {
                        %>
                        <a href="login.jsp" class="nav-item nav-link active">Inicio de Sesión</a>
                        <%
                        } else {
                        %>
                        <a href="SvCerrarSesion" class="nav-item nav-link active">Cerrar Sesión</a>           
                        <a href="SvPublicacionesUsu" class="nav-item nav-link active"><%= usu.getNombre()%></a>
                        <%
                            }
                        %>
                    </div>
                </div>
            </nav>
        </div>

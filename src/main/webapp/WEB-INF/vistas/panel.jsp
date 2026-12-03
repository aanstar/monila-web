<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" import="co.com.monila.modelo.Perfil, java.time.LocalTime, java.time.ZoneId" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<jsp:include page="/WEB-INF/vistas/fragmentos/encabezado.jsp">
    <jsp:param name="titulo" value="Mi panel"/>
</jsp:include>

<%-- Scriptlet: arma el saludo según la hora de Colombia --%>
<%
    Perfil perfil = (Perfil) session.getAttribute("perfil");
    int hora = LocalTime.now(ZoneId.of("America/Bogota")).getHour();
    String saludo = hora < 12 ? "Buenos días" : (hora < 18 ? "Buenas tardes" : "Buenas noches");
%>

<section class="tarjeta">
    <h1><%= saludo %>, <c:out value="${sessionScope.perfil.nombre}"/></h1>
    <p>Esta es tu cuenta de MONILA.</p>

    <dl class="datos">
        <dt>Correo</dt>
        <dd><c:out value="${sessionScope.perfil.correo}"/></dd>
        <dt>Cédula</dt>
        <dd><c:out value="${sessionScope.perfil.cedula}"/></dd>
        <dt>Celular</dt>
        <dd><c:out value="${sessionScope.perfil.telefono}"/></dd>
        <dt>Rol</dt>
        <dd><c:out value="${sessionScope.perfil.rol}"/></dd>
        <dt>Cliente desde</dt>
        <dd><fmt:formatDate value="${sessionScope.perfil.fechaRegistro}" pattern="dd/MM/yyyy"/></dd>
    </dl>

    <% if (perfil != null && perfil.esAdministrador()) { %>
        <p><a class="boton" href="<c:url value='/perfiles'/>">Administrar usuarios</a></p>
    <% } %>
</section>

<%@ include file="/WEB-INF/vistas/fragmentos/pie.jspf" %>

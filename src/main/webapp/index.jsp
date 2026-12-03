<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<jsp:include page="/WEB-INF/vistas/fragmentos/encabezado.jsp">
    <jsp:param name="titulo" value="Inicio"/>
</jsp:include>

<section class="hero">
    <h1>Café de especialidad, a tu ritmo</h1>
    <p>Crea tu cuenta en MONILA para hacer tus pedidos y recibirlos en casa.</p>
    <p>
        <a class="boton" href="<c:url value='/registro'/>">Crear cuenta</a>
        <a class="boton boton-claro" href="<c:url value='/login'/>">Ya tengo cuenta</a>
    </p>
</section>

<%@ include file="/WEB-INF/vistas/fragmentos/pie.jspf" %>

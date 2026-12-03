<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" isErrorPage="true" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<jsp:include page="/WEB-INF/vistas/fragmentos/encabezado.jsp">
    <jsp:param name="titulo" value="Error"/>
</jsp:include>

<section class="tarjeta centrado">
    <h1>
        <c:choose>
            <c:when test="${pageContext.errorData.statusCode == 403}">Acceso no permitido</c:when>
            <c:when test="${pageContext.errorData.statusCode == 404}">Página no encontrada</c:when>
            <c:otherwise>Algo salió mal</c:otherwise>
        </c:choose>
    </h1>
    <p>Código de error: <c:out value="${pageContext.errorData.statusCode}"/></p>
    <p><a class="boton" href="${pageContext.request.contextPath}/">Volver al inicio</a></p>
</section>

<%@ include file="/WEB-INF/vistas/fragmentos/pie.jspf" %>

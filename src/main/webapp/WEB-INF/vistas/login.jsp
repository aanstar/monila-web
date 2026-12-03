<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<jsp:include page="/WEB-INF/vistas/fragmentos/encabezado.jsp">
    <jsp:param name="titulo" value="Iniciar sesión"/>
</jsp:include>

<section class="tarjeta tarjeta-formulario">
    <h1>Iniciar sesión</h1>

    <%-- Avisos que llegan por la URL con el método GET: /login?registrado=1 y /login?salio=1 --%>
    <c:if test="${param.registrado == '1'}">
        <div class="aviso aviso-ok" role="status">Tu cuenta fue creada. Ya puedes iniciar sesión.</div>
    </c:if>
    <c:if test="${param.salio == '1'}">
        <div class="aviso aviso-ok" role="status">Cerraste sesión correctamente.</div>
    </c:if>
    <c:if test="${not empty error}">
        <div class="aviso aviso-error" role="alert"><c:out value="${error}"/></div>
    </c:if>

    <%-- Formulario HTML que envía correo y contraseña por POST al servlet LoginServlet --%>
    <form method="post" action="${pageContext.request.contextPath}/login">
        <label for="correo">Correo electrónico</label>
        <input type="email" id="correo" name="correo" required autofocus
               value="<c:out value='${correoIngresado}'/>">

        <label for="clave">Contraseña</label>
        <input type="password" id="clave" name="clave" required autocomplete="current-password">

        <button type="submit" class="boton boton-ancho">Entrar</button>
    </form>

    <p class="centrado">¿No tienes cuenta? <a href="${pageContext.request.contextPath}/registro">Regístrate</a></p>
</section>

<%@ include file="/WEB-INF/vistas/fragmentos/pie.jspf" %>

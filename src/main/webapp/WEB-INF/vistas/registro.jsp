<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<jsp:include page="/WEB-INF/vistas/fragmentos/encabezado.jsp">
    <jsp:param name="titulo" value="Crear cuenta"/>
</jsp:include>

<section class="tarjeta tarjeta-formulario">
    <h1>Crear cuenta</h1>
    <p class="ayuda">Necesitamos tu cédula para poder facturar tus compras.</p>

    <c:if test="${not empty errores.general}">
        <div class="aviso aviso-error" role="alert"><c:out value="${errores.general}"/></div>
    </c:if>

    <%-- Formulario HTML que envía los datos por POST al servlet RegistroServlet --%>
    <form method="post" action="${pageContext.request.contextPath}/registro" novalidate>

        <label for="nombre">Nombre completo</label>
        <input type="text" id="nombre" name="nombre" maxlength="100" required
               value="<c:out value='${formulario.nombre}'/>">
        <c:if test="${not empty errores.nombre}"><span class="error"><c:out value="${errores.nombre}"/></span></c:if>

        <label for="cedula">Cédula</label>
        <input type="text" id="cedula" name="cedula" inputmode="numeric" maxlength="10" required
               value="<c:out value='${formulario.cedula}'/>">
        <c:if test="${not empty errores.cedula}"><span class="error"><c:out value="${errores.cedula}"/></span></c:if>

        <label for="telefono">Celular</label>
        <input type="tel" id="telefono" name="telefono" inputmode="numeric" maxlength="10" required
               value="<c:out value='${formulario.telefono}'/>">
        <c:if test="${not empty errores.telefono}"><span class="error"><c:out value="${errores.telefono}"/></span></c:if>

        <label for="correo">Correo electrónico</label>
        <input type="email" id="correo" name="correo" maxlength="120" required
               value="<c:out value='${formulario.correo}'/>">
        <c:if test="${not empty errores.correo}"><span class="error"><c:out value="${errores.correo}"/></span></c:if>

        <label for="clave">Contraseña</label>
        <input type="password" id="clave" name="clave" minlength="8" required autocomplete="new-password">
        <span class="ayuda">Mínimo 8 caracteres, con mayúscula, minúscula y número.</span>
        <c:if test="${not empty errores.clave}"><span class="error"><c:out value="${errores.clave}"/></span></c:if>

        <label for="confirmacion">Confirmar contraseña</label>
        <input type="password" id="confirmacion" name="confirmacion" required autocomplete="new-password">
        <c:if test="${not empty errores.confirmacion}"><span class="error"><c:out value="${errores.confirmacion}"/></span></c:if>

        <button type="submit" class="boton boton-ancho">Crear cuenta</button>
    </form>

    <p class="centrado">¿Ya tienes cuenta? <a href="${pageContext.request.contextPath}/login">Inicia sesión</a></p>
</section>

<%@ include file="/WEB-INF/vistas/fragmentos/pie.jspf" %>

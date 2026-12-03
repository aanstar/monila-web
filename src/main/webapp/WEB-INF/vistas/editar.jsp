<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<jsp:include page="/WEB-INF/vistas/fragmentos/encabezado.jsp">
    <jsp:param name="titulo" value="Editar usuario"/>
</jsp:include>

<section class="tarjeta tarjeta-formulario">
    <h1>Editar usuario</h1>

    <c:if test="${not empty errores.general}">
        <div class="aviso aviso-error" role="alert"><c:out value="${errores.general}"/></div>
    </c:if>

    <%-- Formulario POST hacia PerfilEditarServlet; el id viaja en un campo oculto --%>
    <form method="post" action="${pageContext.request.contextPath}/perfiles/editar" novalidate>
        <input type="hidden" name="id" value="${formulario.idPerfil}">

        <label for="cedula">Cédula</label>
        <input type="text" id="cedula" name="cedula" value="<c:out value='${formulario.cedula}'/>" readonly>

        <label for="correo">Correo electrónico</label>
        <input type="email" id="correo" name="correo" value="<c:out value='${formulario.correo}'/>" readonly>

        <label for="nombre">Nombre completo</label>
        <input type="text" id="nombre" name="nombre" maxlength="100" required
               value="<c:out value='${formulario.nombre}'/>">
        <c:if test="${not empty errores.nombre}"><span class="error"><c:out value="${errores.nombre}"/></span></c:if>

        <label for="telefono">Celular</label>
        <input type="tel" id="telefono" name="telefono" inputmode="numeric" maxlength="10" required
               value="<c:out value='${formulario.telefono}'/>">
        <c:if test="${not empty errores.telefono}"><span class="error"><c:out value="${errores.telefono}"/></span></c:if>

        <label for="rol">Rol</label>
        <select id="rol" name="rol">
            <c:forTokens var="r" items="cliente,administrador,cajero,cocina,domiciliario" delims=",">
                <option value="${r}" ${formulario.rol == r ? 'selected' : ''}>${r}</option>
            </c:forTokens>
        </select>
        <c:if test="${not empty errores.rol}"><span class="error"><c:out value="${errores.rol}"/></span></c:if>

        <label for="estado">Estado</label>
        <select id="estado" name="estado">
            <option value="1" ${formulario.activo ? 'selected' : ''}>Activo</option>
            <option value="0" ${!formulario.activo ? 'selected' : ''}>Inactivo</option>
        </select>

        <div class="fila-botones">
            <button type="submit" class="boton">Guardar cambios</button>
            <a class="boton boton-claro" href="${pageContext.request.contextPath}/perfiles">Cancelar</a>
        </div>
    </form>
</section>

<%@ include file="/WEB-INF/vistas/fragmentos/pie.jspf" %>

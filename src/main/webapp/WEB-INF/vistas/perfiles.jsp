<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<jsp:include page="/WEB-INF/vistas/fragmentos/encabezado.jsp">
    <jsp:param name="titulo" value="Usuarios"/>
</jsp:include>

<section class="tarjeta">
    <h1>Usuarios registrados</h1>

    <%-- Mensajes de resultado: llegan por la URL (GET) como /perfiles?msg=editado --%>
    <c:choose>
        <c:when test="${param.msg == 'editado'}"><div class="aviso aviso-ok" role="status">Usuario actualizado.</div></c:when>
        <c:when test="${param.msg == 'eliminado'}"><div class="aviso aviso-ok" role="status">Usuario eliminado.</div></c:when>
        <c:when test="${param.msg == 'propio'}"><div class="aviso aviso-error" role="alert">No puedes eliminar tu propia cuenta.</div></c:when>
        <c:when test="${param.msg == 'noexiste'}"><div class="aviso aviso-error" role="alert">El usuario no existe.</div></c:when>
        <c:when test="${param.msg == 'error'}"><div class="aviso aviso-error" role="alert">No se pudo completar la acción.</div></c:when>
    </c:choose>
    <c:if test="${not empty error}">
        <div class="aviso aviso-error" role="alert"><c:out value="${error}"/></div>
    </c:if>

    <%-- Formulario de búsqueda con el método GET: los datos viajan en la URL (?buscar=...) --%>
    <form class="busqueda" method="get" action="${pageContext.request.contextPath}/perfiles">
        <label for="buscar" class="sr-only">Buscar</label>
        <input type="search" id="buscar" name="buscar" placeholder="Buscar por nombre, cédula o correo"
               value="<c:out value='${buscar}'/>">
        <button type="submit" class="boton">Buscar</button>
        <c:if test="${not empty buscar}">
            <a class="boton boton-claro" href="${pageContext.request.contextPath}/perfiles">Limpiar</a>
        </c:if>
    </form>

    <div class="tabla-envoltura">
        <table>
            <thead>
                <tr>
                    <th>Nombre</th><th>Cédula</th><th>Correo</th><th>Celular</th>
                    <th>Rol</th><th>Estado</th><th>Registro</th><th>Acciones</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="p" items="${perfiles}">
                    <tr>
                        <td><c:out value="${p.nombre}"/></td>
                        <td><c:out value="${p.cedula}"/></td>
                        <td><c:out value="${p.correo}"/></td>
                        <td><c:out value="${p.telefono}"/></td>
                        <td><c:out value="${p.rol}"/></td>
                        <td>
                            <c:choose>
                                <c:when test="${p.activo}"><span class="etiqueta etiqueta-ok">Activo</span></c:when>
                                <c:otherwise><span class="etiqueta etiqueta-off">Inactivo</span></c:otherwise>
                            </c:choose>
                        </td>
                        <td><fmt:formatDate value="${p.fechaRegistro}" pattern="dd/MM/yyyy"/></td>
                        <td class="acciones">
                            <%-- Editar: enlace GET con el id como parámetro --%>
                            <a class="boton boton-claro" href="${pageContext.request.contextPath}/perfiles/editar?id=${p.idPerfil}">Editar</a>
                            <%-- Eliminar: formulario POST con confirmación --%>
                            <form method="post" action="${pageContext.request.contextPath}/perfiles/eliminar"
                                  onsubmit="return confirm('¿Eliminar a este usuario? Esta acción no se puede deshacer.');">
                                <input type="hidden" name="id" value="${p.idPerfil}">
                                <button type="submit" class="boton boton-peligro">Eliminar</button>
                            </form>
                        </td>
                    </tr>
                </c:forEach>
                <c:if test="${empty perfiles}">
                    <tr><td colspan="8" class="centrado">No se encontraron usuarios.</td></tr>
                </c:if>
            </tbody>
        </table>
    </div>
</section>

<%@ include file="/WEB-INF/vistas/fragmentos/pie.jspf" %>

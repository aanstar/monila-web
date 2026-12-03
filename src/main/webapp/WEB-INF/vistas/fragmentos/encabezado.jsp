<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title><c:out value="${param.titulo}" default="MONILA"/> | MONILA</title>
    <link rel="preconnect" href="https://fonts.googleapis.com">
    <link href="https://fonts.googleapis.com/css2?family=Nunito:wght@400;600;700&family=Playfair+Display:wght@600;700&display=swap" rel="stylesheet">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/monila.css">
</head>
<body>
<header class="barra">
    <a class="marca" href="${pageContext.request.contextPath}/">MONILA</a>
    <nav>
        <c:choose>
            <c:when test="${not empty sessionScope.perfil}">
                <a href="${pageContext.request.contextPath}/panel">Mi panel</a>
                <c:if test="${sessionScope.perfil.rol == 'administrador'}">
                    <a href="${pageContext.request.contextPath}/perfiles">Usuarios</a>
                </c:if>
                <form class="form-salir" method="post" action="${pageContext.request.contextPath}/salir">
                    <button type="submit" class="boton boton-claro">Cerrar sesión</button>
                </form>
            </c:when>
            <c:otherwise>
                <a href="${pageContext.request.contextPath}/login">Iniciar sesión</a>
                <a class="boton" href="${pageContext.request.contextPath}/registro">Crear cuenta</a>
            </c:otherwise>
        </c:choose>
    </nav>
</header>
<main class="contenido">

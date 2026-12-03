# MONILA – Módulo de usuarios (servlets + JSP)

Evidencia **GA7-220501096-AA2-EV02** – Módulos de software codificados y probados.

Módulo de **registro, inicio de sesión y administración de usuarios** de la página web de la cafetería MONILA, hecho con Java, servlets, JSP y MySQL (JDBC).

## Qué incluye

| Requisito de la rúbrica | Dónde está |
|---|---|
| Formularios HTML con servlets | `registro.jsp` → `RegistroServlet`, `login.jsp` → `LoginServlet`, `editar.jsp` → `PerfilEditarServlet`, `perfiles.jsp` (buscar y eliminar) |
| Métodos GET y POST | GET: mostrar formularios, `?buscar=`, `?id=`, `?msg=`. POST: registro, login, editar, eliminar, salir |
| Elementos de JSP | Directivas `page`, `taglib` e `include`; acciones `jsp:include` y `jsp:param`; scriptlets y expresiones (`panel.jsp`, `pie.jspf`); EL y JSTL (`c:if`, `c:choose`, `c:forEach`, `c:forTokens`, `fmt:formatDate`); `isErrorPage` |
| Versionamiento | Git + GitHub (ver más abajo) |

## Estructura

```
monila-web/
├── pom.xml
├── database/monila_perfiles.sql
└── src/main
    ├── java/co/com/monila
    │   ├── modelo/Perfil.java
    │   ├── dao/PerfilDAO.java
    │   ├── servlet/ (Registro, Login, Logout, Panel, Perfiles, PerfilEditar, PerfilEliminar)
    │   ├── filtro/ (CodificacionFiltro, AutenticacionFiltro)
    │   └── util/ (ConexionBD, Seguridad, Validador)
    └── webapp
        ├── index.jsp
        ├── css/monila.css
        └── WEB-INF
            ├── web.xml
            └── vistas/ (registro, login, panel, perfiles, editar, error .jsp + fragmentos/)
```


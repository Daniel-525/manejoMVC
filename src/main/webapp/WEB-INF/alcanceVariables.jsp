<!--
Autor: Cristian Arias
Fecha y versión: 25/11/2025  |  Versión: 1.0
Descripción:
Página JSP que muestra variables almacenadas en diferentes alcances
(request, session y application), mostrando los valores de los objetos Rectangulo.
Se mantienen los posibles errores o inconsistencias que tenga el código original.
-->

<!-- Define el tipo de documento HTML -->
<!DOCTYPE html>

<!-- Inicio del documento HTML -->
<html>
<!-- Cabecera del documento -->
<head>
    <!-- Define tipo de contenido y codificación -->
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <!-- Título de la página -->
    <title>Alcance de Variables</title>
</head>
<!-- Cuerpo del documento -->
<body>
<!-- Encabezado principal -->
<h1>Alcance de Variables</h1>
<br/>
<!-- Sección de variable en alcance request -->
Variable request:
Base: ${rectanguloRequest.base}
Altura: ${rectanguloRequest.altura}
Area: ${rectanguloRequest.area}
<br/><br/>
<!-- Sección de variable en alcance session -->
Variable session:
Base: ${rectanguloSession.base}
Altura: ${rectanguloSession.altura}
Area: ${rectanguloSession.area}
<br/><br/>
<!-- Sección de variable en alcance application -->
Variable application:
Base: ${rectanguloApplication.base}
Altura: ${rectanguloApplication.altura}
Area: ${rectanguloApplication.area}
<br/><br/>
<!-- Enlace para regresar a la página de inicio -->
<a href="${pageContext.request.contextPath}/index.jsp">Regresar al inicio</a>

</body>
</html>

<!--
Autor: Cristian Arias
Fecha y versión: 25/11/2025  |  Versión: 1.0
Descripción:
Página JSP encargada de mostrar variables recibidas desde un servlet,
incluyendo valores almacenados en diferentes alcances (request y sesión),
y mostrando las propiedades del objeto Rectangulo.
-->

<!-- Indica el tipo de documento HTML utilizado. -->
<!DOCTYPE html>

<!-- Inicio del documento HTML. -->
<html>

<!-- Sección de cabecera del documento. -->
<head>

    <!-- Define el tipo de contenido y codificación de caracteres. -->
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">

    <!-- Título que aparecerá en la pestaña del navegador. -->
    <title>Despliegue de Variables</title>

</head>

<!-- Cuerpo del documento donde se mostrarán los datos. -->
<body>

<!-- Encabezado principal de la página. -->
<h1>Despliegue de Variables</h1>

<!-- Muestra la variable almacenada en el alcance request. -->
Variable en alcance request: ${mensaje}

<!-- Salto de línea para separación visual. -->
<br/><br/>

<!-- Texto descriptivo para variables en el alcance de sesión. -->
Variable en alcance sesion:
<br/>

<!-- Título para identificar los datos del rectángulo. -->
Rectangulo:
<br/>

<!-- Muestra el valor de la base del rectángulo desde sesión. -->
Base: ${rectangulo.base}
<br/>

<!-- Muestra el valor de la altura. -->
Altura: ${rectangulo.altura}
<br/>

<!-- Muestra el área calculada del rectángulo. -->
Area: ${rectangulo.area}
<br/><br/>

<!-- Enlace para volver a la página de inicio usando el contexto de la aplicación. -->
<a href="${pageContext.request.contextPath}/index.jsp">Regresar al inicio</a>

</body>
</html>

<!--
Autor: Cristian Arias
Fecha y versión: 25/11/2025  |  Versión: 1.0
Descripción:
Página principal del ejemplo MVC. Permite interactuar con el servlet controlador
enviando distintas acciones para agregar o listar variables en distintos alcances.
-->

<!-- Define el tipo de documento HTML utilizado -->
<!DOCTYPE html>

<!-- Inicio del documento HTML -->
<html>

<!-- Sección de cabecera del documento -->
<head>

    <!-- Define el tipo de contenido y codificación de caracteres -->
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">

    <!-- Título que aparecerá en la pestaña del navegador -->
    <title>Ejemplo MVC</title>

</head>

<!-- Cuerpo del documento donde se muestran los enlaces y mensajes -->
<body>

<!-- Encabezado principal de la página -->
<h1>Ejemplo MVC</h1>

<!-- Salto de línea para separación visual -->
<br/>

<!-- Muestra un mensaje enviado desde el servlet, con estilo de color rojo -->
<div style="color:red">${mensaje}</div>

<!-- Salto de línea para separación visual -->
<br/>

<!-- Enlace al servlet controlador sin enviar ningún parámetro -->
<a href="${pageContext.request.contextPath}/ServletControlador">
    Link al servlet controlador sin parametros
</a>

<!-- Saltos de línea para separación visual -->
<br/><br/>

<!-- Enlace al servlet controlador enviando la acción "agregarVariables" -->
<a href="${pageContext.request.contextPath}/ServletControlador?accion=agregarVariables">
    Link al servlet controlador para agregar las variables
</a>

<!-- Saltos de línea para separación visual -->
<br/><br/>

<!-- Enlace al servlet controlador enviando la acción "listarVariables" -->
<a href="${pageContext.request.contextPath}/ServletControlador?accion=listarVariables">
    Link al servlet controlador para listar variables
</a>

</body>
</html>

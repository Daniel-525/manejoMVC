/*
 * Autor: Cristian Arias
 * Fecha y versión: 25/11/2025  |  Versión: 1.0
 * Descripción:
 * Servlet que controla el manejo de variables en diferentes alcances
 * (request, session y application). Recibe acciones desde la vista,
 * crea objetos Rectangulo y los almacena según el alcance solicitado.
 */

// Define el paquete donde se encuentra este servlet.
package controlador;

// Importa clases para redirigir solicitudes a vistas JSP.
import jakarta.servlet.RequestDispatcher;

// Importa la clase que permite acceder al contexto global de la aplicación.
import jakarta.servlet.ServletContext;

// Excepción de entrada y salida.
import java.io.IOException;

// Excepción propia de los servlets.
import jakarta.servlet.ServletException;

// Permite declarar un servlet mediante anotaciones.
import jakarta.servlet.annotation.WebServlet;

// Clase base que usan todos los servlets HTTP.
import jakarta.servlet.http.HttpServlet;

// Representa la solicitud enviada por el cliente.
import jakarta.servlet.http.HttpServletRequest;

// Representa la respuesta enviada hacia el cliente.
import jakarta.servlet.http.HttpServletResponse;

// Maneja la sesión del usuario.
import jakarta.servlet.http.HttpSession;

// Importa el JavaBean Rectangulo.
import modelo.Rectangulo;

/**
 * Servlet encargado de manejar acciones relacionadas con el manejo de variables
 * en diferentes alcances (request, session, application).
 */

// Define el nombre del servlet y la URL en la que responderá.
@WebServlet(name = "ServletControlador", urlPatterns = {"/ServletControlador"})
public class ServletControlador extends HttpServlet {

    /**
     * Metodo que procesa tanto solicitudes GET como POST.
     */

    // Inicia el metodo principal que maneja toda la lógica del servlet.
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Obtiene el parámetro "accion" enviado desde el formulario o URL.
        String accion = request.getParameter("accion");

        // Crea un objeto Rectangulo que será almacenado en request scope.
        Rectangulo rectanguloRequest = new Rectangulo(2, 1);

        // Crea otro Rectangulo para el session scope.
        Rectangulo rectanguloSession = new Rectangulo(3,4);

        // Crea un Rectangulo para el application scope.
        Rectangulo rectanguloApplication = new Rectangulo(5,6);

        // Verifica si la acción solicitada es "agregarVariables".
        if("agregarVariables".equals(accion)){

            // Agrega el rectángulo al alcance request.
            request.setAttribute("rectanguloRequest", rectanguloRequest);

            // Obtiene la sesión del usuario; si no existe, la crea.
            HttpSession sesion = request.getSession();

            // Agrega el rectángulo al alcance session.
            sesion.setAttribute("rectanguloSession", rectanguloSession);

            // Obtiene el contexto general de la aplicación.
            ServletContext application = this.getServletContext();

            // Agrega el rectángulo al alcance application.
            application.setAttribute("rectanguloApplication", rectanguloApplication);

            // Agrega un mensaje para mostrar en la vista.
            request.setAttribute("mensaje", "Las variables fueron agregadas");

            // Redirige internamente hacia index.jsp.
            request.getRequestDispatcher("index.jsp").forward(request, response);

        }
        // Verifica si la acción solicitada es "listarVariables".
        else if("listarVariables".equals(accion)){

            // Redirige al JSP que muestra las variables en sus diferentes alcances.
            request.getRequestDispatcher("WEB-INF/alcanceVariables.jsp").forward(request, response);

        }
        // Si no se envió ninguna acción válida...
        else{

            // Agrega un mensaje indicando que la acción no es válida.
            request.setAttribute("mensaje", "Acción no proporcionada o desconocida");

            // Redirige de vuelta a index.jsp.
            request.getRequestDispatcher("index.jsp").forward(request, response);
        }

    }

    // Maneja solicitudes GET llamando al metodo processRequest.
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Llama al metodo que contiene la lógica general.
        processRequest(request, response);
    }

    // Maneja solicitudes POST llamando al metodo processRequest.
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Llama al metodo que contiene la lógica general.
        processRequest(request, response);
    }

    // Devuelve una breve descripción del servlet.
    @Override
    public String getServletInfo() {
        // Retorna una descripción simple del servlet.
        return "Short description";
    }

}

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Timestamp;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(urlPatterns = {"/GuardarServlet"})
public class GuardarServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // 1. Recibir lo que escribiste en la pagina web
        int id = Integer.parseInt(request.getParameter("id"));
        String nombre = request.getParameter("nombre");
        String email = request.getParameter("email");
        String clave = request.getParameter("clave");

        // 2. Usar TU codigo viejo para crear el objeto
        Usuario u = new Usuario();
        u.setIdUsuario(id);
        u.setNombre(nombre);
        u.setEmail(email);
        u.setContrasena(clave);
        u.setTipoUsuario("cliente");
        u.setCreatedAt(new Timestamp(System.currentTimeMillis()));

        // 3. Guardarlo en la Base de Datos usando TU DAO
        UsuarioDAO dao = new UsuarioDAO();
        dao.insertar(u);

        // 4. Decir que todo salio bien
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        out.println("<h1>Usuario Guardado con Exito</h1>");
        out.println("<a href='index.html'>Volver</a>");
    }
}
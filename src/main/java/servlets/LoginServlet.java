package servlets;

import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import classes.Veterinario;
import classes.VeterinarioDAO;

@WebServlet("/Login")
public class LoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public LoginServlet() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		RequestDispatcher rd = request.getRequestDispatcher("/login.jsp");
		rd.forward(request, response);
	}
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String usuario = request.getParameter("usuario");
		String senha = request.getParameter("senha");
		
		VeterinarioDAO veterinarioDao = new VeterinarioDAO();
		Veterinario veterinario = veterinarioDao.autenticar(usuario, senha);

		if (veterinario != null) {
		    request.setAttribute("usuario", veterinario.getNome());
		    RequestDispatcher rd = request.getRequestDispatcher("/paginaPrincipal.jsp");
		    rd.forward(request, response);
		} else {
		    response.getWriter().println("Usuário ou senha incorretos");
		}
	}

}

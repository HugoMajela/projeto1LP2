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

@WebServlet("/VeterinarioController")
public class VeterinarioController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public VeterinarioController() {
        super();
    }
    
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String acao = request.getParameter("acao");
		VeterinarioDAO veterinarioDao = new VeterinarioDAO();
		
		if(acao == null) {
			ArrayList<Veterinario> veterinarios = veterinarioDao.getAll();
			request.setAttribute("veterinarios", veterinarios);
		    RequestDispatcher rd = request.getRequestDispatcher("/veterinarios.jsp");
		    rd.forward(request, response);
		} else if (acao.equals("editar")) {
			Veterinario veterinario = veterinarioDao.selecionarPorId(Integer.parseInt(request.getParameter("id")));
			request.setAttribute("veterinario", veterinario);
		    RequestDispatcher rd = request.getRequestDispatcher("/editarVeterinario.jsp");
		    rd.forward(request, response);
		} else if (acao.equals("excluir")) {
			int id = Integer.parseInt(request.getParameter("id"));
			Veterinario veterinario = veterinarioDao.selecionarPorId(id);
			veterinarioDao.deletar(veterinario);
		    response.sendRedirect("VeterinarioController");
		}
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		Veterinario veterinario;
		VeterinarioDAO veterinarioDao = new VeterinarioDAO();
		
		int id = Integer.parseInt(request.getParameter("id"));
		String nome = request.getParameter("nome");
		int idade = Integer.parseInt(request.getParameter("idade"));
		String telefone = request.getParameter("telefone");
		String usuario = request.getParameter("usuario");
		String senha = request.getParameter("senha");
		
		veterinario = new Veterinario(id, nome, idade, telefone, usuario, senha);
		
		if(id > 0) {
			veterinarioDao.atualizar(veterinario);
		} else {
			veterinarioDao.inserir(veterinario);
		}
		
		response.sendRedirect("VeterinarioController");
	}

}

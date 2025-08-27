package com.livro.dev;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.LinkedList;


/**
 * Servlet implementation class LivroServlet
 */
@WebServlet("/LivroServlet")
public class LivroServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public LivroServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		 processRequest(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		processRequest(request, response);
	}
	
	protected void processRequest(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
		response.setContentType("text/html;charset=UTF-8");
		Livro liv = new Livro();
		int ano = Integer.parseInt(request.getParameter("ano"));
		liv.setAno(ano);
		liv.setAutor(request.getParameter("autor"));
		liv.setEditora(request.getParameter("editora"));
		liv.setGenero(request.getParameter("genero"));
		liv.setNome(request.getParameter("nome"));
		liv.setSinopse(request.getParameter("sinopse"));
		
		LinkedList<Livro> livros = new LinkedList<Livro>();
		
		if(request.getSession().getAttribute("livros")!= null) {
			livros = (LinkedList<Livro>) request.getSession().getAttribute("livros");
		}
		
		livros.add(liv);
		
		
		request.getSession().setAttribute("livros", livros);			
		
		
		
		request.getRequestDispatcher("lista_livros.jsp").forward(request, response);
		
		
	
	}
	

}

package com.livro.dev;

public class Livro {
	
	private String nome, genero, editora, sinopse, autor;
	private int ano;
	
	
	
	
	public String getAutor() {
		return autor;
	}
	public void setAutor(String autor) {
		this.autor = autor;
	}
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public String getGenero() {
		return genero;
	}
	public void setGenero(String genero) {
		this.genero = genero;
	}
	public String getEditora() {
		return editora;
	}
	public void setEditora(String editora) {
		this.editora = editora;
	}
	public String getSinopse() {
		return sinopse;
	}
	public void setSinopse(String sinopse) {
		this.sinopse = sinopse;
	}
	public int getAno() {
		return ano;
	}
	public void setAno(int ano) {
		this.ano = ano;
	}
	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("Livro [nome=");
		builder.append(nome);
		builder.append(", genero=");
		builder.append(genero);
		builder.append(", editora=");
		builder.append(editora);
		builder.append(", sinopse=");
		builder.append(sinopse);
		builder.append(", autor=");
		builder.append(autor);
		builder.append(", ano=");
		builder.append(ano);
		builder.append("]");
		return builder.toString();
	}
	
	
	
	

}

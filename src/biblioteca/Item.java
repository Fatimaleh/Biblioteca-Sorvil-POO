package biblioteca;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

@SuppressWarnings("unused")
abstract class Item {
	protected String titulo;
	protected String autor;

	public Item(String titulo, String autor) {
		this.titulo = titulo;
		this.autor = autor;
	}

	public String getTitulo() {
		return titulo;
	}

	public String getAutor() {
		return autor;
	}

	public abstract String obterInformacoes();
}
package biblioteca;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Emprestimo {
    private Usuario usuario;        
    private Item item;              
    private LocalDate dataEmprestimo;
    private LocalDate dataDevolucao;
    private boolean devolvido;
    
    public Emprestimo(Usuario usuario, Item item, int diasEmprestimo) {
        this.usuario = usuario;
        this.item = item;
        this.dataEmprestimo = LocalDate.now();
        this.dataDevolucao = dataEmprestimo.plusDays(diasEmprestimo);
        this.devolvido = false;
    }
    
    public Emprestimo(Biblioteca biblioteca) {
		// TODO Auto-generated constructor stub
	}

	public void devolver() {
        this.devolvido = true;
        System.out.println(item.getTitulo() + " devolvido por " + usuario.getNome());
    }
    
    public Usuario getUsuario() { return usuario; }
    public Item getItem() { return item; }
    public LocalDate getDataEmprestimo() { return dataEmprestimo; }
    public LocalDate getDataDevolucao() { return dataDevolucao; }
    public boolean isDevolvido() { return devolvido; }
    
    public void exibirInfo() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        System.out.println("Empréstimo: " + item.getTitulo() + 
                         " para " + usuario.getNome() +
                         " (" + usuario.getTipoUsuario() + ")" +
                         " | Data: " + dataEmprestimo.format(formatter) +
                         " | Devolução: " + dataDevolucao.format(formatter) +
                         " | Status: " + (devolvido ? "Devolvido" : "Em aberto"));
    }
}
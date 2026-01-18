package biblioteca;

import java.util.ArrayList;
import java.util.List;

public class SistemaBiblioteca {
    private List<Item> itens;
    private List<Usuario> usuarios;
    private List<Emprestimo> emprestimos;
    private static int totalOperacoes = 0;
    
    public SistemaBiblioteca() {
        this.itens = new ArrayList<>();
        this.usuarios = new ArrayList<>();
        this.emprestimos = new ArrayList<>();
    }
    
    public void adicionarItem(Item item) {
        itens.add(item);
        totalOperacoes++;
        System.out.println("Item adicionado: " + item.getTitulo());
    }
    
    public void cadastrarUsuario(Usuario usuario) {
        usuarios.add(usuario);
        totalOperacoes++;
        System.out.println("Usuário cadastrado: " + usuario.getNome());
    }
    
    public Emprestimo fazerEmprestimo(Usuario usuario, Item item, int dias) {
        Emprestimo emprestimo = new Emprestimo(usuario, item, dias);
        emprestimos.add(emprestimo);
        totalOperacoes++;
        System.out.println("Empréstimo realizado: " + item.getTitulo() + " para " + usuario.getNome());
        return emprestimo;
    }
    
    public void devolverEmprestimo(Emprestimo emprestimo) {
        emprestimo.devolver();
    }
    
    public static int getTotalOperacoes() {
        return totalOperacoes;
    }
    
    public List<Item> getItens() { return itens; }
    public List<Usuario> getUsuarios() { return usuarios; }
    public List<Emprestimo> getEmprestimos() { return emprestimos; }
}
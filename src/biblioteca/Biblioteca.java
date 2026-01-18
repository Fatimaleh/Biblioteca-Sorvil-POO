package biblioteca;

public class Biblioteca {
    private String nome;
    private String endereco;
    private Emprestimo sistemaEmprestimo;
    
    public Biblioteca(String nome, String endereco) {
        this.nome = nome;
        this.endereco = endereco;
        this.sistemaEmprestimo = new Emprestimo(this);
    }
    
    public String getNome() {
        return nome;
    }
    
    public Emprestimo getSistemaEmprestimo() {
        return sistemaEmprestimo;
    }
    
    public void mostrarInfo() {
        System.out.println("Biblioteca: " + nome + ", Endereço: " + endereco);
    }
}
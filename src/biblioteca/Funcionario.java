package biblioteca;

public class Funcionario extends Usuario {
    private String cargo;
    private static int totalFuncionarios = 0;
    
    public Funcionario(String nome, String matricula, String cargo) {
        super(nome, matricula);
        this.cargo = cargo;
        totalFuncionarios++;
    }
    
    public String getCargo() {
        return cargo;
    }
    
    public static int getTotalFuncionarios() {
        return totalFuncionarios;
    }

    @Override
    public String getTipoUsuario() {
        return "Funcionário (" + cargo + ")";
    }
}
package biblioteca;

public class Aluno extends Usuario {
    private String curso;
    
    public Aluno(String nome, String matricula, String curso) {
        super(nome, matricula);
        this.curso = curso;
    }
    
    @Override
    public String getTipoUsuario() {
        return "Aluno - " + curso;
    }
    
    public String getCurso() {
        return curso;
    }
}
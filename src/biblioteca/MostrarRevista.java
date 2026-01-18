package biblioteca;

class MostrarRevista extends Item {
    private int edicao;
    private String mesPublicacao;
    
    public MostrarRevista(String titulo, String autor, int edicao, String mesPublicacao) {
        super(titulo, autor);
        this.edicao = edicao;
        this.mesPublicacao = mesPublicacao;
    }
    
    @Override
    public String obterInformacoes() {
        return "Revista: " + titulo + ", Edição: " + edicao + ", Mês: " + mesPublicacao;
    }
    
    public int getEdicao() {
        return edicao;
    }
}
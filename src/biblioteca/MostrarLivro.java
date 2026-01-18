package biblioteca;

class MostrarLivro extends Item {
    private String editora;
    
    public MostrarLivro(String titulo, String autor, String editora) {
        super(titulo, autor);
        this.editora = editora;
    }
    
    @Override
    public String obterInformacoes() {
        return "Livro: " + titulo + ", Autor: " + autor + ", Editora: " + editora;
    }
    
    public String getEditora() {
        return editora;
    }
}
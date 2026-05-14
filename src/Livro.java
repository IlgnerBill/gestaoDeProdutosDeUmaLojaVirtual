public class Livro extends Produto {

    String editora;
    String autor;
    String genero;

    public Livro(float id, String nome, float preco, String descricao, String editora, String autor, String genero) {
        this.id = id;
        this.nome = nome;
        this.preco = preco;
        this.descricao = descricao;
        this.editora = editora;
        this.autor = autor;
        this.genero = genero;
    }

    public String getEditora() {
        return editora;
    }

    public void setEditora(String editora) {
        this.editora = editora;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public void mostrarDetalhes() {
        System.out.println ("ID: " + id);
        System.out.println ("Nome: " + nome);
        System.out.println ("Preço: " + preco);
        System.out.println ("Descrição: " + descricao);
        System.out.println ("Editora: " + editora);
        System.out.println ("Autor: " + autor);
        System.out.println ("Genero: " + genero);
    }
}


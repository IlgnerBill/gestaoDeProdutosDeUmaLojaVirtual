public class Roupa extends Produto {

    String marca;
    String tamanho;
    String material;

    public Roupa(float id, String nome, float preco, String descricao, String marca, String tamanho, String material) {
        this.id = id;
        this.nome = nome;
        this.preco = preco;
        this.descricao = descricao;
        this.marca = marca;
        this.tamanho = tamanho;
        this.material = material;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getTamanho() {
        return tamanho;
    }

    public void setTamanho(String tamanho) {
        this.tamanho = tamanho;
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }

    public void mostraDetalhes() {
        System.out.println ("ID: " + id);
        System.out.println ("Nome: " + nome);
        System.out.println ("Preço: " + preco);
        System.out.println ("Descrição: " + descricao);
        System.out.println ("Marca: " + marca);
        System.out.println ("Tamanho: " + tamanho);
        System.out.println ("Material: " + material);
    }
}

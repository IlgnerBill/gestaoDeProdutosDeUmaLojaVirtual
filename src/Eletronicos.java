public class Eletronicos extends Produto {

    String fabricante;
    int garantia;

    public Eletronicos(float id, String nome, float preco, String descricao, String fabricante, int garantia) {
        this.id = id;
        this.nome = nome;
        this.preco = preco;
        this.descricao = descricao;
        this.fabricante = fabricante;
        this.garantia = garantia;
    }

    public String getFabricante() {
        return fabricante;
    }

    public void setFabricante(String fabricante) {
        this.fabricante = fabricante;
    }

    public int getGarantia() {
        return garantia;
    }

    public void setGarantia(int garantia) {
        this.garantia = garantia;
    }

    public void mostraDetalhes() {
        System.out.println ("ID: " + id);
        System.out.println ("Nome: " + nome);
        System.out.println ("Preço: " + preco);
        System.out.println ("Descrição: " + descricao);
        System.out.println ( "Fsbricante: " + fabricante);
        System.out.println ("Garantia: " + garantia);
    }
}

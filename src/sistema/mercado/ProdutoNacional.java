package sistema.mercado;

public class ProdutoNacional extends Produto {
    private String fabricante;

    public ProdutoNacional(String nome, double precoBase, String categoria, String codigoBarras, String fabricante) {
        super(nome, precoBase, categoria, codigoBarras);
        this.fabricante = fabricante;
    }

    public String getFabricante() {
        return fabricante;
    }

    public void setFabricante(String fabricante) {
        this.fabricante = fabricante;
    }

    public double calcularPrecoFinal() {
        // Preço final é igual ao preço base
        return getPrecoBase();
    }
}

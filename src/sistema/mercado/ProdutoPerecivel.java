package sistema.mercado;

	public class ProdutoPerecivel extends Produto {
	    private String dataValidade;

	    public ProdutoPerecivel(String nome, double precoBase, String categoria, String codigoBarras, String dataValidade) {
	        super(nome, precoBase, categoria, codigoBarras);
	        this.dataValidade = dataValidade;
	    }

	    public String getDataValidade() {
	        return dataValidade;
	    }

	    public void setDataValidade(String dataValidade) {
	        this.dataValidade = dataValidade;
	    }

	    public double calcularPrecoFinal() {
	        // Aplica 20% de desconto no preço base
	        return getPrecoBase() * 0.8;
	    }
	}
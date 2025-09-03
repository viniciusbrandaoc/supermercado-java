package sistema.mercado;

	public class ProdutoImportado extends Produto {
	    private String paisOrigem;

	    public ProdutoImportado(String nome, double precoBase, String categoria, String codigoBarras, String paisOrigem) {
	        super(nome, precoBase, categoria, codigoBarras);
	        this.paisOrigem = paisOrigem;
	    }

	    public String getPaisOrigem() {
	        return paisOrigem;
	    }

	    public void setPaisOrigem(String paisOrigem) {
	        this.paisOrigem = paisOrigem;
	    }

	    public double calcularPrecoFinal() {
	        // Aplica taxa de 15% sobre o preço base
	        return getPrecoBase() * 1.15;
	    }
	}
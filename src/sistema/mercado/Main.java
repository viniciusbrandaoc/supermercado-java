package sistema.mercado;

public class Main {
	 public static void main(String[] args) {
	     
	 Produto perecivel = new ProdutoPerecivel("Leite", 5.0, "Laticínios", "123456789", "10/09/2025");
	 Produto importado = new ProdutoImportado("Chocolate Belga", 20.0, "Doces", "987654321", "Bélgica");
	 Produto nacional = new ProdutoNacional("Arroz", 10.0, "Grãos", "555666777", "Fazenda Boa");

	        Produto[] produtos = {perecivel, importado, nacional};

	 for (Produto produto : produtos) {
	      System.out.println("Produto: " + produto.getNome());
	      System.out.println("Categoria: " + produto.getCategoria());
	      System.out.println("Código de Barras: " + produto.getCodigoBarras());
	      System.out.println("Preço Base: R$ " + produto.getPrecoBase());
	      System.out.println("Preço Final: R$ " + produto.calcularPrecoFinal());
	      System.out.println("-------------------------------");
	        }
	    }
	}
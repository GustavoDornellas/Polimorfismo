package aula10;

public class Main {

	public static void main(String[] args) {
		
		Estoque estoque = new Estoque();
		
		estoque.setProduto("Iphone 15");
		estoque.getproduto();
	
		estoque.setPreco(4990);
		estoque.getpreco();
		
		estoque.adicionarEstoque(15);
		estoque.vender(3);
		
		estoque.visualizarProduto();
		
	}

}

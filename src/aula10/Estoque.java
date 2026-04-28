package aula10;
import java.text.DecimalFormat;

public class Estoque {

	private double preco;
	private int quantidade;
	private String produto;
	DecimalFormat df = new DecimalFormat("0.00");

	
	public String getproduto() {
		return produto;
	}
	
	public void setProduto(String nome) {
		if (nome != null && !nome.trim().isEmpty()) {
		this.produto = nome;
		} else
			System.out.println("Nome Inválido!");
	}
	
	public void visualizarProduto() {
		System.out.println("Nome: " +  produto);
		System.out.println("Preço: " + df.format(preco));
		System.out.println("Quantidade: " + quantidade);
		
		
	}
	
	public double getpreco() {
		return preco;
	}
	
	public void setPreco (double valor) {
		if (valor > 0) {
		this.preco = valor;
	} else
		System.out.println("Valor Inválido!");
	}
	
	public void adicionarEstoque(int quantidade) {
		if (quantidade > 0) {
		this.quantidade += quantidade;
		}else
			System.out.println("Valor Inválido!");

	}
	
	public void vender(int quantidade) {
		if(quantidade <= this.quantidade) {
		this.quantidade -= quantidade;
	} else
		System.out.println("Quantidade Inválida!");
	}
}


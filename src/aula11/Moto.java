package aula11;

public class Moto extends Veiculo{
	@Override
	public void calcularPreco(int qtdHoras) {
		int calc = qtdHoras * 10;
		
		System.out.println("               🏍️ Moto               ");
		System.out.println("-------------------------------------");
		System.out.println("     Modelo: " + this.modelo);
		System.out.println("     Placa: " + this.placa);
		System.out.println("     Cor: " + this.cor);
		System.out.println("-------------------------------------");
		System.out.println("💰    O valor a pagar é: R$" + calc);
		System.out.println("-------------------------------------");
		System.out.println("");
	}
}

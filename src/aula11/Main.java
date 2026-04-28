package aula11;

public class Main {

	public static void main(String[] args) {

		Carro carro = new Carro();
		Moto moto = new Moto();
		
		carro.setPlaca("FGI3814");
		carro.setModelo("Ix35");
		carro.setCor("Branco");
		carro.setQntPortas(5);
		carro.setHorarioEntrada("19:20");
		carro.calcularPreco(5);
	
		moto.setPlaca("BOQ0T35");
		moto.setModelo("Hayabusa");
		moto.setCor("Branco");
		moto.setHorarioEntrada("19:00");
		moto.calcularPreco(5);
	}
}

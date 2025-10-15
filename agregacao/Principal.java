package backend.aula12.agregacao;

public class Principal {

	public static void main(String[] args) {
		Motor motor = new Motor("V8 Biturbo");
		
		Carro carro = new Carro("Audi RS6", motor);
		
		System.out.println("Carro: " + carro.getModelo() + "\nMotor: " + motor.getTipo());
	}

}

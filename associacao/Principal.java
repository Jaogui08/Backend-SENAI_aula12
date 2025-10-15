package backend.aula12.associacao;

public class Principal {

	public static void main(String[] args) {
		Universidade universidade = new Universidade("UFSCar");
		
		Estudante estudante = new Estudante("João", universidade);
		
		System.out.println("Estudante: " + estudante.getNome() + "\nUniversidade: " + universidade.getNome());
	}

}

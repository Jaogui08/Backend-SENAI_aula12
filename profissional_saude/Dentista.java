package backend.aula12.profissional_saude;

public class Dentista extends ProfissionalSaude{
	private String cro;
	
	public Dentista(String nome, String especialidade, int valorConsulta, String cro) {
		super(nome, especialidade, valorConsulta);
		this.cro = cro;
	}
	
	public String getCro() {
		return cro;
	}
	public void setCro(String cro) {
		this.cro = cro;
	}
	
	@Override
	public void agendarConsulta() {
		System.out.println("Sua consulta com o dentista " + getNome() +" está marcada para o dia 25/10");
	}
}

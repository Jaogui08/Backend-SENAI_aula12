package backend.aula12.profissional_saude;

public class Principal {

	public static void main(String[] args) {
		Medico medico = new Medico("Matheus", "Cardiologia", 165, "CRM/SP 123456");
		System.out.println("Médico:");
		System.out.println("Nome: " + medico.getNome());
		System.out.println("Especialidade: " + medico.getEspecialidade());
		System.out.println("Valor da consulta: R$" + medico.getValorConsulta());
		System.out.println("CRM: " + medico.getCrm());
		medico.agendarConsulta();

		Dentista dentista = new Dentista("Roberto", "Ortodontia", 179, "CRO/PR 654321");
		System.out.println("\nDentista:");
		System.out.println("Nome: " + dentista.getNome());
		System.out.println("Especialidade: " + dentista.getEspecialidade());
		System.out.println("Valor da consulta: R$" + dentista.getValorConsulta());
		System.out.println("CRO: " + dentista.getCro());
		dentista.agendarConsulta();
		
		Fisioterapeuta fisioterapeuta = new Fisioterapeuta("Denise", "Esportiva", 175, "CREFITO/n° 123456-F");
		System.out.println("\nFisioterapeuta:");
		System.out.println("Nome: " + fisioterapeuta.getNome());
		System.out.println("Especialidade: " + fisioterapeuta.getEspecialidade());
		System.out.println("Valor da consulta: R$" + fisioterapeuta.getValorConsulta());
		System.out.println("CREFITO: " + fisioterapeuta.getCrefito());
		fisioterapeuta.agendarConsulta();
	}

}

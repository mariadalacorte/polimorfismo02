package Polimorfismo02;

public class ProfissionaisSaude {
	private String nome;
	private String especialidade;
	private int valorConsulta;
	
	public ProfissionaisSaude (String nome, String especialidade, int valorConsulta) {
		this.nome = nome;
		this.especialidade = especialidade;
		this.valorConsulta = valorConsulta;
	}
	
	public void agendarConsulta (String data, String hora) {
		System.out.println("A consulta está agendada para as" +data + "no dia" + hora);
	}
	
	public String getNome () {
		return nome;
	}
	public void setNome (String nome) {
		this.nome = nome;
	}
	
	public String getEspecialidade () {
		return especialidade;
	}
	public void setEspecialidade (String especialidade) {
		this.especialidade = especialidade;
	}
	
	public int getValorConsulta () {
		return valorConsulta;
	}
	public void setValorConsulta () {
		this.valorConsulta = valorConsulta;
	}
	
}
	
	
package Polimorfismo02;

public class Dentista extends ProfissionaisSaude{
	private String cro;
	
	public Dentista (String nome, String especialidade, int valorConsulta, String cro){
		super (nome, especialidade, valorConsulta);
		this.cro = cro;
	}
	
	@Override
	public void agendarConsulta (String data, String hora) {
		System.out.println("");
	}
	
	public String getCro () {
		return cro;
	}
	public void setCro (String cro) {
		this.cro = cro;
	}
}

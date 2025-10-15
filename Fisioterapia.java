package Polimorfismo02;

public class Fisioterapia extends ProfissionaisSaude{
	private String crefto;
	public Fisioterapia(String nome, String especialidade, int valorConsulta, String crefto) {
		super (nome, especialidade, valorConsulta);
		this.crefto = crefto;
	}
	
	@Override
	public void agendarConsulta (String hora, String data) {
		System.out.println ("");
	}
	
	public String getCrefto () {
		return crefto;
	}
	public void setCrefto (String crefto) {
		this.crefto = crefto;
	}
}

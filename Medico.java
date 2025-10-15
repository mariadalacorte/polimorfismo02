package Polimorfismo02;

public class Medico extends ProfissionaisSaude{
	private String crm;
	public Medico (String nome, String especialidade, int valorConsulta, String crm) {
		super (nome, especialidade, valorConsulta);
		this.crm = crm;
	}
	@Override
	public void agendarConsulta (String data, String hora){
		System.out.println("A consulta está agendada para o dia" +data + "as" +hora);
	}
	public String getCrm () {
		return crm;
	}
	public void setCrm (String crm) {
		this.crm = crm;
	}
}

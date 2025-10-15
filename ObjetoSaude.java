package Polimorfismo02;

import java.util.Scanner;

public class ObjetoSaude {

	public static void main(String[] args) {
		Scanner ler = new Scanner (System.in); 
		
		Medico medico = new Medico ("Jolinho", "Cirurgião", 9000, "123456");
		System.out.println ("Informe a data da consulta: ");
		String data = ler.next();
		System.out.println ("Informe a hora da consulta: ");
		String hora = ler.next();
		System.out.println ("Sua consulta é no dia: " + data + "as: " + hora);
		System.out.println ("Informações do Médico: ");
		System.out.println (medico.getNome());
		System.out.println (medico.getEspecialidade());
		System.out.println (medico.getValorConsulta());
		System.out.println (medico.getCrm());
		
		System.out.println ("------------------------------");
		
		Dentista dentista = new Dentista ("Julinha", "Idoso", 5000, "123456");
		System.out.println ("Informe a data da consulta: ");
		String data1 = ler.next();
		System.out.println ("Informe a hora da consulta: ");
		String hora1 = ler.next();
		System.out.println ("Sua consulta é no dia: " + data + "as: " + hora);
		System.out.println ("Informações do Dentista: ");
		System.out.println (dentista.getNome());
		System.out.println (dentista.getEspecialidade());
		System.out.println (dentista.getValorConsulta());
		System.out.println (dentista.getCro());
		
		System.out.println ("------------------------------");
		
		Fisioterapia fisioterapia = new Fisioterapia ("Jelinha", "Idoso", 2900, "123456");
		System.out.println ("Informe a data da consulta: ");
		String data2 = ler.next();
		System.out.println ("Informe a hora da consulta: ");
		String hora2 = ler.next();
		System.out.println ("Sua consulta é no dia: " + data + "as: " + hora);
		System.out.println ("Informações do DFisioterapeuta: ");
		System.out.println (fisioterapia.getNome());
		System.out.println (fisioterapia.getEspecialidade());
		System.out.println (fisioterapia.getValorConsulta());
		System.out.println (fisioterapia.getCrefto());
	}

}

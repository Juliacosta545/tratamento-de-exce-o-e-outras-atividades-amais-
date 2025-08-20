package atividades20do08de2025;

import java.util.Scanner;

public class Atividade3Objeto {
	public static void main(String[] args) {
		
		Atividade3 atividade1 = new Atividade3();
		Atividade3 atividade2 = new Atividade3();
		
		Scanner ler = new Scanner(System.in);
		
		// ENTRADA DE DADOS DA ATIVIDADE OU PESSOA 1 //
		atividade1.setId(17);
		atividade1.setNome("Julia Rodrigues");
		atividade1.setPassword(12345);
		atividade1.setPermissão("juju");
		atividade1.setUsuario("Jukia");
		
		System.out.println("   ");
		
		// ENTRADA DE DADOS DA ATIVIDADE OU PESSOA 2 //
		atividade2.setId(16);
		atividade2.setNome("Thalia");
		atividade2.setPassword(98765);
		atividade2.setPermissão("thata");
		atividade2.setUsuario("tatata");
		
		System.out.println();
		
		//SAIDA DOS DADOS //
		atividade1.exibirUsuario();
		atividade2.exibirUsuario();
		
		System.out.println();
		
		System.out.println("muito obrigada !!!");
		
		
		
		
	}

}

package atividades20do08de2025;

import java.util.Scanner;

public class Atividade4Objeto { 
	public static void main(String[] args) {
		Atividade4 atividade1 = new Atividade4();
		Atividade4 atividade2 = new Atividade4();
		
		Scanner ler = new Scanner(System.in);
		
		// ENTRADA DE DADOS DA ATIVIDADE OU PESSOA 1 //
		atividade1.setNomeFantasia("Jujuba cremosa ");
		atividade1.setId(1745);
		atividade1.setCnpj("eueueu");
		atividade1.setEmail("@juju");
		atividade1.setInscricaoEstadual("Jukia");
		atividade1.setEndereco("Jardim Fogaça");
		atividade1.setFone("careca");
		
		
		System.out.println("   ");
		
		// ENTRADA DE DADOS DA ATIVIDADE OU PESSOA 2 //
		atividade2.setNomeFantasia("maria da pedra ");
		atividade2.setId(17234);
		atividade2.setCnpj("pedraaaa");
		atividade2.setEmail("@maria");
		atividade2.setInscricaoEstadual(" maria rita ");
		atividade2.setEndereco("Bela vista");
		atividade2.setFone("flor");
		
		System.out.println();
		
		//SAIDA DOS DADOS //
		atividade1.exibirUsuario();
		atividade2.exibirUsuario();
		
		System.out.println();
		
		System.out.println("muito obrigada !!!");
	}

}

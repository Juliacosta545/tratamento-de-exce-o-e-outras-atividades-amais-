package atividades20do08de2025;

import java.util.Scanner;

public class Atividade2Objeto {
	public static void main(String[] args) {
		Atividade2 computador1 = new Atividade2();
		Atividade2 computador2 = new Atividade2();
		
		Scanner ler = new Scanner(System.in);
		
		// COMPUTADOR 1 //
		computador1.setMarca("Sansung");
		computador1.setModelo("Galaxy Book4");
		computador1.setCor("cinza");
		computador1.setValor("caro");
		
	System.out.println();
	
	    // COMPUTADOR 2 //
	computador2.setMarca("Apple");
	computador2.setModelo("MacBook Pro");
	computador2.setCor("cinza");
	computador2.setValor("muito caro");
	
	System.out.println();
	
	//SAIDA DOS DADOS// // COMPUTADOR 1//
	System.out.println(computador1.getMarca());
	System.out.println(computador1.getModelo());
	System.out.println(computador1.getCor());
	System.out.println(computador1.getValor());
	
	System.out.println();
	
	
	//SAIDA DOS DADOS// // COMPUTADOR 2//
	System.out.println(computador2.getMarca());
	System.out.println(computador2.getModelo());
	System.out.println(computador2.getCor());
	System.out.println(computador2.getValor());
	
	System.out.println();
	
	
	System.out.println("obrigada !");
		
		
		
	}

}

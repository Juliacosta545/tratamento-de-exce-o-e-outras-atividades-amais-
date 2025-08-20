package atividades20do08de2025;

import java.util.Scanner;


public class Atividade1Objeto {
	public static void main(String[] args) {
		Atividade1 cadeira1 = new Atividade1();
		Atividade1 cadeira2 = new Atividade1();
		
		Scanner ler = new Scanner(System.in);
		
		System.out.println("Informe a marca da cadeiar 1:  ");
		cadeira1.setMarca(ler.next());
		System.out.println("Informe o modelo da cadeira 1:  ");
		cadeira1.setModelo(ler.next());
		System.out.println("Informe a cor da cadeira 1:  ");
		cadeira1.setCor(ler.next());
		System.out.println("Informe o tamanho da cadeira 1:  ");
		cadeira1.setTamanho(ler.next());
		
		System.out.println();
		
		System.out.println("Informe a marca da cadeiar 2:  ");
		cadeira2.setMarca(ler.next());
		System.out.println("Informe o modelo da cadeira 2:  ");
		cadeira2.setModelo(ler.next());
		System.out.println("Informe a cor da cadeira 2:  ");
		cadeira2.setCor(ler.next());
		System.out.println("Informe o tamanho da cadeira 2:  ");
		cadeira2.setTamanho(ler.next());
		
		
   System.out.println();
   
       // CADEIRA 1 //
  System.out.println(cadeira1.getMarca());
  System.out.println(cadeira1.getModelo());
  System.out.println(cadeira1.getCor());
  System.out.println(cadeira1.getTamanho());
	
	System.out.println();
	
	   // CADEIRA 2 //
	  System.out.println(cadeira2.getMarca());
	  System.out.println(cadeira2.getModelo());
	  System.out.println(cadeira2.getCor());
	  System.out.println(cadeira2.getTamanho());
	
	System.out.println();
	
	System.out.println("Obrigado por responder tudo !");
		
	}

}

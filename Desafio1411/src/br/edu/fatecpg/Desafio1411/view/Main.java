package br.edu.fatecpg.Desafio1411.view;

import br.edu.fatecpg.Desafio1411.model.Conta;

public class Main {

	public static void main(String[] args) {
		Conta banco = new Conta("123", "admin");
		Conta davi = new Conta("666", "Davi");
		System.out.println(banco.addContaCorrente(davi));
		System.out.println(banco.exibirContaCorrentes());
		System.out.println(davi.depositar("666", 100));
		System.out.println(banco.exibirContaCorrentes());
	}

}

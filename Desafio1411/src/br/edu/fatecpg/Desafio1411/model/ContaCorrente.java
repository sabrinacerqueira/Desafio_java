package br.edu.fatecpg.Desafio1411.model;

public class ContaCorrente extends Conta{
	
	private double chequeEspecial;

	public ContaCorrente(String conta, String titular, double chequeEspecial) {
		super(conta, titular);
		this.chequeEspecial = chequeEspecial;
	}

	public double getChequeEspecial() {
		return chequeEspecial;
	}

	public void setChequeEspecial(double chequeEspecial) {
		this.chequeEspecial = chequeEspecial;
	}

	@Override
	public String addContaCorrente(Conta c) {
		return super.addContaCorrente(c);
	}
	@Override
	public String exibirContaCorrentes() {
		return super.exibirContaCorrentes();
	}
	
	
		
}

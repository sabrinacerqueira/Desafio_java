package br.edu.fatecpg.Desafio1411.model;

public class ContaPoupanca extends Conta{
	

	public ContaPoupanca(String conta, String titular, double chequeEspecial) {
		super(conta, titular);
	}

	
	@Override
	public String getConta() {
		// TODO Auto-generated method stub
		return super.getConta();
	}

	@Override
	public void setConta(String conta) {
		// TODO Auto-generated method stub
		super.setConta(conta);
	}

	@Override
	public String getTitular() {
		// TODO Auto-generated method stub
		return super.getTitular();
	}

	@Override
	public void setTitular(String titular) {
		// TODO Auto-generated method stub
		super.setTitular(titular);
	}

	@Override
	public double getSaldo() {
		// TODO Auto-generated method stub
		return super.getSaldo();
	}

	@Override
	public void setSaldo(double saldo) {
		// TODO Auto-generated method stub
		super.setSaldo(saldo);
	}

	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return super.toString();
	}

	@Override
	public String addContaPoupanca(Conta c) {
		// TODO Auto-generated method stub
		return super.addContaPoupanca(c);
	}

	@Override
	public String exibirContaPoupancas() {
		// TODO Auto-generated method stub
		return super.exibirContaPoupancas();
	}
	
	
}

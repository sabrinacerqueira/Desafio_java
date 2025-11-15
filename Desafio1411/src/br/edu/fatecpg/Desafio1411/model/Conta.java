package br.edu.fatecpg.Desafio1411.model;

import java.util.ArrayList;
import java.util.List;

public class Conta {
	private List<Conta>contaPoupanca = new ArrayList<>();
	private String conta;
	private String titular;
	private double saldo;
	private double chequeEspecial = 1000;
	private List<Conta>contaCorrente = new ArrayList<>();
	
	public Conta(String titular, String conta) {
		super();
		this.titular = titular;
		this.conta = conta;	
	}
	public String getConta() {
		return conta;
	}
	public void setConta(String conta) {
		this.conta = conta;
	}
	public String getTitular() {
		return titular;
	}
	public void setTitular(String titular) {
		this.titular = titular;
	}
	public double getSaldo() {
		return saldo;
	}
	public void setSaldo(double saldo) {
		this.saldo = saldo;
	}
	
	public String addContaCorrente(Conta c) {
		contaCorrente.add(c);	
		return "Conta criada com sucesso!";
		}
	
	public String exibirContaCorrentes() {
		String info ="";
		for(Conta c:contaCorrente) {
			 info += c.toString()+"\n";
		}
		return info;
	}

	public String addContaPoupanca(Conta c) {
		contaPoupanca.add(c);	
		return "Conta criada com sucesso!";
		}	
	
	public String exibirContaPoupancas() {
		String info ="";
		for(Conta c:contaPoupanca) {
			 info += c.toString()+"\n";
		}
		return info;
	}
	
	public String sacarSaldo(String c,double valor) {
		for(Conta conta: contaCorrente) {
			if(c.equals(conta.getConta())) {
				if(valor <= conta.getSaldo()) {
					conta.setSaldo(conta.getSaldo() - valor);
					return "Saque realizado com sucesso!";
				}else {
					return "Valor inválido para saque!";
			}
		}
		for(Conta contap: contaPoupanca) {
			if(c.equals(contap.getConta())) {
					return "Tipo de Conta inválido para saque.";
			}
		}		
	}
		return "Conta inválida!";	
	}
	public String depositar(String c, double valor) {
			for(Conta conta: contaCorrente) {
				if(c.equals(conta.getConta())) {
					if(valor > 0 && valor < this.chequeEspecial) {
						conta.setSaldo(conta.getSaldo() + valor);
						return "Depósito realizado com sucesso!";
					}else {
					return "Valor inválido para depósito!";
				}
			}
		}
			for(Conta contap: contaPoupanca) {
				if(c.equals(contap.getConta())) {
					if(valor > 0 && valor < this.chequeEspecial) {
						contap.setSaldo(contap.getSaldo() + valor);
						return "Depósito realizado com sucesso!";
					}else {
						return "Valor inválido para depósito!";
					}
				}
			}		
		
			return "Conta inválida!";	
	}
	
	public String transferir(String c, String d, double valor) {
	
	for(Conta conta: contaCorrente) {
		if(c.equals(conta.getConta())) {
			if(valor > 0 && valor <= conta.getSaldo()) {
				conta.setSaldo(conta.getSaldo() - valor);	
				for(Conta contad: contaCorrente) {
					if(d.equals(contad.getConta())) {
						contad.setSaldo(contad.getSaldo()+valor);
						return "Transferência realizada com sucesso!";
					}
				}
			}else {
				return "Valor inválido para tranferência!";
			}
		}
	}
		for(Conta contap: contaPoupanca) {
			if(c.equals(contap.getConta())) {
				if(valor > 0 && valor <= contap.getSaldo()) {
					contap.setSaldo(contap.getSaldo() - valor);	
					for(Conta contad: contaPoupanca) {
						if(d.equals(contad.getConta())) {
							contad.setSaldo(contad.getSaldo()+valor);
							return "Transferência realizada com sucesso!";
						}
					}
				}else {
					return "Valor inválido para tranferência!";
				}
			}
		}
	return "Conta inválida!";	
}
	
	
	@Override
	public String toString() {
		return "Conta [conta=" + conta + ", titular=" + titular + ", saldo=" + saldo + "]";
	}
	
}

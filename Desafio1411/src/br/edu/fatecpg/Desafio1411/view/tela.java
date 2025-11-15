package br.edu.fatecpg.Desafio1411.view;

import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.JTextPane;
import javax.swing.border.EmptyBorder;

import br.edu.fatecpg.Desafio1411.model.Conta;
import javax.swing.border.LineBorder;
import java.awt.Color;
import java.awt.Font;

public class tela extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField numeroc;
	private JTextField titularc;
	private JTextField valorOpcoes;
	private JTextField numerocOpcoes;
	private JTextField destinatario;


	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					tela frame = new tela();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}


	public tela() {
		setBackground(new Color(240, 240, 240));
		
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 590, 515);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(64, 128, 128));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JTextPane console = new JTextPane();
		console.setBackground(new Color(209, 233, 233));
		console.setBounds(10, 244, 536, 214);
		contentPane.add(console);
		
		Conta banco = new Conta("admin", "123");
		
		JLabel lblNewLabel = new JLabel("Conta");
		lblNewLabel.setFont(new Font("Georgia", Font.BOLD, 12));
		lblNewLabel.setForeground(new Color(48, 97, 97));
		lblNewLabel.setBounds(31, 36, 57, 14);
		contentPane.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Titular");
		lblNewLabel_1.setFont(new Font("Georgia", Font.BOLD, 12));
		lblNewLabel_1.setForeground(new Color(48, 97, 97));
		lblNewLabel_1.setBounds(31, 61, 57, 14);
		contentPane.add(lblNewLabel_1);
		
		numeroc = new JTextField();
		numeroc.setBounds(87, 36, 86, 20);
		contentPane.add(numeroc);
		numeroc.setColumns(10);
		
		titularc = new JTextField();
		titularc.setBounds(87, 60, 86, 20);
		contentPane.add(titularc);
		titularc.setColumns(10);
		
		JButton exibirContaCorrente = new JButton("Exibir Contas Correntes");
		exibirContaCorrente.setBackground(new Color(39, 80, 80));
		exibirContaCorrente.setFont(new Font("Georgia", Font.BOLD, 12));
		exibirContaCorrente.setForeground(new Color(255, 255, 255));
		exibirContaCorrente.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				console.setText(banco.exibirContaCorrentes());
			}
		});
		exibirContaCorrente.setBounds(46, 169, 201, 23);
		contentPane.add(exibirContaCorrente);
		
		JButton btnCriarContaCorrente = new JButton("Criar conta corrente");
		btnCriarContaCorrente.setBackground(new Color(39, 80, 80));
		btnCriarContaCorrente.setFont(new Font("Georgia", Font.BOLD, 12));
		btnCriarContaCorrente.setForeground(new Color(255, 255, 255));
		btnCriarContaCorrente.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String titular = titularc.getText();
				String conta = numeroc.getText();
				
				Conta c = new Conta(titular, conta);
				
				console.setText(banco.addContaCorrente(c));
			}
		});
		
		btnCriarContaCorrente.setBounds(46, 101, 201, 23);
		contentPane.add(btnCriarContaCorrente);
		
		JButton btnNewButton_1 = new JButton("Depositar");
		btnNewButton_1.setBackground(new Color(39, 80, 80));
		btnNewButton_1.setForeground(new Color(255, 255, 255));
		btnNewButton_1.setFont(new Font("Georgia", Font.BOLD, 12));
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String contac = numerocOpcoes.getText();
				double valor = Double.parseDouble(valorOpcoes.getText());
				
				console.setText(banco.depositar(contac, valor));
			}
		});
		btnNewButton_1.setBounds(374, 135, 108, 23);
		contentPane.add(btnNewButton_1);
		
		JButton btnNewButton_2 = new JButton("Sacar");
		btnNewButton_2.setBackground(new Color(39, 80, 80));
		btnNewButton_2.setForeground(new Color(255, 255, 255));
		btnNewButton_2.setFont(new Font("Georgia", Font.BOLD, 12));
		btnNewButton_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String contac = numerocOpcoes.getText();
				double valor = Double.parseDouble(valorOpcoes.getText());
				
				console.setText(banco.sacarSaldo(contac, valor));
			}
		});
		btnNewButton_2.setBounds(374, 168, 108, 23);
		contentPane.add(btnNewButton_2);
		
		JButton btnNewButton_3 = new JButton("Transferir");
		btnNewButton_3.setBackground(new Color(39, 80, 80));
		btnNewButton_3.setForeground(new Color(255, 255, 255));
		btnNewButton_3.setFont(new Font("Georgia", Font.BOLD, 12));
		btnNewButton_3.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String contac = numerocOpcoes.getText();
				String contad = destinatario.getText();
				double valor = Double.parseDouble(valorOpcoes.getText());
				
				console.setText(banco.transferir(contac, contad, valor));
				
			}
		});
		btnNewButton_3.setBounds(372, 202, 110, 23);
		contentPane.add(btnNewButton_3);
		
		valorOpcoes = new JTextField();
		valorOpcoes.setBounds(396, 71, 86, 20);
		contentPane.add(valorOpcoes);
		valorOpcoes.setColumns(10);
		
		JLabel Valor = new JLabel("Valor");
		Valor.setFont(new Font("Georgia", Font.BOLD, 12));
		Valor.setForeground(new Color(48, 97, 97));
		Valor.setBounds(307, 74, 46, 14);
		contentPane.add(Valor);
		
		JButton btnCriarContaPoupanca = new JButton("Criar conta poupança");
		btnCriarContaPoupanca.setBackground(new Color(39, 80, 80));
		btnCriarContaPoupanca.setFont(new Font("Georgia", Font.BOLD, 12));
		btnCriarContaPoupanca.setForeground(new Color(255, 255, 255));
		btnCriarContaPoupanca.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String titular = titularc.getText();
				String conta = numeroc.getText();
				
				Conta c = new Conta(titular, conta);
				
				console.setText(banco.addContaPoupanca(c));
			}
		});
		btnCriarContaPoupanca.setBounds(46, 135, 201, 23);
		contentPane.add(btnCriarContaPoupanca);
		
		JButton exibirContaPoupanca = new JButton("Exibir Contas Poupanças");
		exibirContaPoupanca.setBackground(new Color(39, 80, 80));
		exibirContaPoupanca.setFont(new Font("Georgia", Font.BOLD, 12));
		exibirContaPoupanca.setForeground(new Color(255, 255, 255));
		exibirContaPoupanca.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				console.setText(banco.exibirContaPoupancas());
			}
		});
		exibirContaPoupanca.setBounds(46, 202, 201, 23);
		contentPane.add(exibirContaPoupanca);
		
		numerocOpcoes = new JTextField();
		numerocOpcoes.setColumns(10);
		numerocOpcoes.setBounds(396, 36, 86, 20);
		contentPane.add(numerocOpcoes);
		
		JLabel lblNewLabel_3 = new JLabel("Conta");
		lblNewLabel_3.setFont(new Font("Georgia", Font.BOLD, 12));
		lblNewLabel_3.setForeground(new Color(48, 97, 97));
		lblNewLabel_3.setBounds(307, 39, 46, 14);
		contentPane.add(lblNewLabel_3);
		
		JLabel lblNewLabel_3_1 = new JLabel("Destinátario");
		lblNewLabel_3_1.setFont(new Font("Georgia", Font.BOLD, 12));
		lblNewLabel_3_1.setForeground(new Color(48, 97, 97));
		lblNewLabel_3_1.setBounds(307, 105, 93, 14);
		contentPane.add(lblNewLabel_3_1);
		
		destinatario = new JTextField();
		destinatario.setColumns(10);
		destinatario.setBounds(395, 102, 86, 20);
		contentPane.add(destinatario);
		
		JLabel lblNewLabel_2 = new JLabel("Opções");
		lblNewLabel_2.setFont(new Font("Georgia", Font.BOLD, 12));
		lblNewLabel_2.setForeground(new Color(48, 97, 97));
		lblNewLabel_2.setBounds(409, 15, 57, 14);
		contentPane.add(lblNewLabel_2);
		
		JPanel panel_1 = new JPanel();
		panel_1.setBackground(new Color(209, 233, 233));
		panel_1.setBorder(new LineBorder(new Color(0, 0, 0)));
		panel_1.setBounds(10, 11, 263, 222);
		contentPane.add(panel_1);
		
		
		JLabel labelConta = new JLabel("Criar Conta");
		panel_1.add(labelConta);
		labelConta.setFont(new Font("Georgia", Font.BOLD, 12));
		labelConta.setForeground(new Color(48, 97, 97));
		
		JPanel panel_1_1 = new JPanel();
		panel_1_1.setBorder(new LineBorder(new Color(0, 0, 0)));
		panel_1_1.setBackground(new Color(209, 233, 233));
		panel_1_1.setBounds(283, 11, 263, 222);
		contentPane.add(panel_1_1);

	}
}

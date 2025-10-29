package view;

import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.ArrayList;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.UIManager;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import datalayer.PessoaDataLayer;
import model.Pessoa;

public class FormPrincipal extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTable tblPessoas;

	public static void main(String[] args) {
		PessoaDataLayer.carregarDados();

		try {
			for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
				if ("Nimbus".equals(info.getName())) {
					UIManager.setLookAndFeel(info.getClassName());
					break;
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					FormPrincipal frame = new FormPrincipal();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public FormPrincipal() {
		setTitle("Sistema de Cadastro de Pessoas");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 670, 315);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(10, 11, 637, 184);
		contentPane.add(scrollPane);

		tblPessoas = new JTable();
		scrollPane.setViewportView(tblPessoas);

		JButton btnIncluir = new JButton("Incluir");
		btnIncluir.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				FormCadastro telaCadastro = new FormCadastro(FormPrincipal.this, null, false);
				telaCadastro.setVisible(true);
				atualizaTabela();
			}
		});
		btnIncluir.setFont(new Font("Tahoma", Font.BOLD, 15));
		btnIncluir.setBounds(10, 205, 120, 48);
		contentPane.add(btnIncluir);

		JButton btnAlterar = new JButton("Alterar");
		btnAlterar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int linhaSelecionada = tblPessoas.getSelectedRow();
				if (linhaSelecionada == -1) {
					JOptionPane.showMessageDialog(FormPrincipal.this, "Por favor, selecione uma linha para alterar.");
				} else {
					Pessoa pessoaSelecionada = PessoaDataLayer.listar().get(linhaSelecionada);
					FormCadastro telaCadastro = new FormCadastro(FormPrincipal.this, pessoaSelecionada, false);
					telaCadastro.setVisible(true);
					atualizaTabela();
				}
			}
		});
		btnAlterar.setFont(new Font("Tahoma", Font.BOLD, 15));
		btnAlterar.setBounds(140, 205, 120, 48);
		contentPane.add(btnAlterar);

		JButton btnExcluir = new JButton("Excluir");
		btnExcluir.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int linhaSelecionada = tblPessoas.getSelectedRow();

				if (linhaSelecionada == -1) {
					JOptionPane.showMessageDialog(FormPrincipal.this, "Por favor, selecione uma linha para excluir.");
				} else {
					int resposta = JOptionPane.showConfirmDialog(FormPrincipal.this,
							"Tem certeza que deseja excluir esta pessoa?", "Confirmação de Exclusão",
							JOptionPane.YES_NO_OPTION);
					if (resposta == JOptionPane.YES_OPTION) {
						Pessoa pessoaSelecionada = PessoaDataLayer.listar().get(linhaSelecionada);
						PessoaDataLayer.excluir(pessoaSelecionada);
						JOptionPane.showMessageDialog(FormPrincipal.this, "Excluído com sucesso!");
						atualizaTabela();
					}
				}
			}
		});
		btnExcluir.setFont(new Font("Tahoma", Font.BOLD, 15));
		btnExcluir.setBounds(270, 205, 120, 48);
		contentPane.add(btnExcluir);

		JButton btnConsultar = new JButton("Consultar");
		btnConsultar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int linhaSelecionada = tblPessoas.getSelectedRow();
				if (linhaSelecionada == -1) {
					JOptionPane.showMessageDialog(FormPrincipal.this, "Por favor, selecione uma linha para consultar.");
				} else {
					Pessoa pessoaSelecionada = PessoaDataLayer.listar().get(linhaSelecionada);
					FormCadastro telaCadastro = new FormCadastro(FormPrincipal.this, pessoaSelecionada, true);
					telaCadastro.setVisible(true);
				}
			}
		});
		btnConsultar.setFont(new Font("Tahoma", Font.BOLD, 15));
		btnConsultar.setBounds(400, 205, 120, 48);
		contentPane.add(btnConsultar);

		JButton btnFechar = new JButton("Fechar");
		btnFechar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				PessoaDataLayer.salvarDados();
				System.exit(0);
			}
		});
		btnFechar.setFont(new Font("Tahoma", Font.BOLD, 15));
		btnFechar.setBounds(530, 205, 117, 48);
		contentPane.add(btnFechar);

		contentPane.setBackground(new Color(235, 245, 255));

		tblPessoas.getTableHeader().setFont(new Font("Tahoma", Font.BOLD, 13));
		tblPessoas.getTableHeader().setBackground(new Color(100, 150, 200));
		tblPessoas.getTableHeader().setForeground(Color.WHITE);

		btnIncluir.setToolTipText("Adicionar uma nova pessoa");
		btnAlterar.setToolTipText("Editar a pessoa selecionada na tabela");
		btnExcluir.setToolTipText("Remover a pessoa selecionada da tabela");
		btnConsultar.setToolTipText("Ver os detalhes da pessoa selecionada");
		btnFechar.setToolTipText("Salvar e fechar o programa");
		
		atualizaTabela();
		
		addWindowListener(new WindowAdapter() {
			@Override
			public void windowClosing(WindowEvent e) {
				PessoaDataLayer.salvarDados();
			}
		});
	}

	public void atualizaTabela() {
		DefaultTableModel modeloTabela = (DefaultTableModel) tblPessoas.getModel();
		modeloTabela.setRowCount(0);

		if (modeloTabela.getColumnCount() == 0) {
			modeloTabela.addColumn("ID");
			modeloTabela.addColumn("Nome");
			modeloTabela.addColumn("E-mail");
		}
		ArrayList<Pessoa> pessoas = PessoaDataLayer.listar();

		for (Pessoa p : pessoas) {
			Object[] linha = new Object[] { p.getId(), p.getNome(), p.getEmail() };
			modeloTabela.addRow(linha);
		}
	}
}
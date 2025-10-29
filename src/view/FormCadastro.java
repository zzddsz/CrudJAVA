package view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;
import datalayer.PessoaDataLayer;
import model.Pessoa;

public class FormCadastro extends JDialog {

	private static final long serialVersionUID = 1L;
	private final JPanel contentPanel = new JPanel();
	private JTextField txtNome;
	private JTextField txtEmail;
	private JButton btnSalvar;
	private JButton btnCancelar;
	private Pessoa pessoaParaEditar;
	
	public FormCadastro(JFrame parent, Pessoa pessoa, boolean modoConsulta) {
		super(parent, true);
		
		setBounds(100, 100, 559, 303);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);
		
		JLabel lblNome = new JLabel("Nome");
		lblNome.setFont(new Font("Tahoma", Font.BOLD, 15));
		lblNome.setBounds(11, 42, 62, 28);
		contentPanel.add(lblNome);
		
		JLabel lblEmail = new JLabel("Email");
		lblEmail.setFont(new Font("Tahoma", Font.BOLD, 15));
		lblEmail.setBounds(11, 118, 48, 19);
		contentPanel.add(lblEmail);
		
		txtNome = new JTextField();
		txtNome.setFont(new Font("Tahoma", Font.PLAIN, 15));
		txtNome.setBounds(83, 36, 449, 41);
		contentPanel.add(txtNome);
		txtNome.setColumns(10);
		
		txtEmail = new JTextField();
		txtEmail.setFont(new Font("Tahoma", Font.PLAIN, 15));
		txtEmail.setColumns(10);
		txtEmail.setBounds(83, 107, 449, 41);
		contentPanel.add(txtEmail);
		
		btnSalvar = new JButton("Salvar");
		btnSalvar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (txtNome.getText().trim().isEmpty() || txtEmail.getText().trim().isEmpty()) {
			        JOptionPane.showMessageDialog(FormCadastro.this, "Nome e E-mail não podem estar vazios.");
			        return;
				}
				
				if (pessoaParaEditar == null) {
					Pessoa novaPessoa = new Pessoa();
			        novaPessoa.setNome(txtNome.getText());
			        novaPessoa.setEmail(txtEmail.getText());
			        PessoaDataLayer.adicionar(novaPessoa);
			        JOptionPane.showMessageDialog(FormCadastro.this, "Salvo com sucesso!");
				} else {
					pessoaParaEditar.setNome(txtNome.getText());
			        pessoaParaEditar.setEmail(txtEmail.getText());
			        JOptionPane.showMessageDialog(FormCadastro.this, "Cadastro alterado!");
			    }
				
				dispose();
			}
		});
		btnSalvar.setFont(new Font("Tahoma", Font.BOLD, 15));
		btnSalvar.setBounds(249, 208, 109, 41);
		contentPanel.add(btnSalvar);
		
		btnCancelar = new JButton("Cancelar");
		btnCancelar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
			}
		});
		btnCancelar.setFont(new Font("Tahoma", Font.BOLD, 15));
		btnCancelar.setBounds(385, 208, 109, 41);
		contentPanel.add(btnCancelar);

		contentPanel.setBackground(new Color(235, 245, 255));
		btnSalvar.setToolTipText("Confirma a operação");
		btnCancelar.setToolTipText("Fecha esta janela sem salvar");
		
		this.pessoaParaEditar = pessoa;
		
		if (pessoaParaEditar != null) {
			txtNome.setText(pessoa.getNome());
			txtEmail.setText(pessoa.getEmail());
		}
		
		if (modoConsulta) {
			setTitle("Consultar Registro");
			txtNome.setEditable(false);
			txtEmail.setEditable(false);
			btnSalvar.setVisible(false);
			btnCancelar.setText("Fechar");
		} else if (pessoaParaEditar != null) {
			setTitle("Alterar Registro");
		} else {
			setTitle("Incluir Novo Registro");	
		}
	}
}
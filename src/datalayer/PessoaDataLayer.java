package datalayer;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import model.Pessoa;

public class PessoaDataLayer {
	
	private static ArrayList<Pessoa> listaPessoas = new ArrayList<>();
	private static int proximoId = 1;
	
	public static void adicionar(Pessoa pessoa) {
		pessoa.setId(proximoId++);
		listaPessoas.add(pessoa);
	}

	public static void alterar(Pessoa pessoaParaAlterar, String novoNome, String novoEmail) {
        pessoaParaAlterar.setNome(novoNome);
        pessoaParaAlterar.setEmail(novoEmail);
    }
	
	public static void excluir(Pessoa pessoa) {
        listaPessoas.remove(pessoa);
    }
	
	public static ArrayList<Pessoa> listar() {
        return listaPessoas;
    }

	
	public static void salvarDados() {
	    try (FileOutputStream fos = new FileOutputStream("dados.bin");
	         ObjectOutputStream oos = new ObjectOutputStream(fos)) {
	        
	        oos.writeObject(listaPessoas);
	        oos.writeObject(proximoId);
	        
	    } catch (Exception e) {
	        System.out.println("Erro ao salvar os dados!");
	        e.printStackTrace();
	    }
	}

	@SuppressWarnings("unchecked")
	public static void carregarDados() {
	    try (FileInputStream fis = new FileInputStream("dados.bin");
	         ObjectInputStream ois = new ObjectInputStream(fis)) {
	        
	        listaPessoas = (ArrayList<Pessoa>) ois.readObject();
	        proximoId = (int) ois.readObject();
	        
	    } catch (Exception e) {
	        System.out.println("Arquivo de dados não encontrado. Começando com lista vazia.");
	    }
	}
}
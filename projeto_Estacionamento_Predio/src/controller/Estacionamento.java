package controller;

import br.fatec.edu.Lista;
import br.fatec.edu.No;
import model.Morador;

public class Estacionamento {

	Lista<Morador>[] tabelaHashEstacionamento;
	
	@SuppressWarnings("unchecked")
	public Estacionamento() {
		tabelaHashEstacionamento = (Lista<Morador>[]) new Lista[10];
		inicializarTabelaHash();
	}

	private void inicializarTabelaHash() {
		
		int tamanho = tabelaHashEstacionamento.length;
		
		for(int i = 0; i < tamanho; i++) {
			tabelaHashEstacionamento[i] = new Lista<>();
		}
	}
	
	
	public void cadastraMorador(Morador morador) {
		
		int posicao = morador.hashCode();
		tabelaHashEstacionamento[posicao].addFirst(morador);
		
	}
	
	public String consultaMorador(Morador morador) throws Exception {
		
		int posicao = morador.hashCode();
		int tamanho = tabelaHashEstacionamento[posicao].size();
		
		for(int i = 0; i < tamanho; i++) {

			Morador m = tabelaHashEstacionamento[posicao].get(i);
			
			if(m.equals(morador)) {
				return m.toString();
			}
		}
		
		throw new Exception("Morador nao encontrado");
	}
	
	public void removerMorador(Morador morador) throws Exception {
		
		int posicao = morador.hashCode();
		int tamanho = tabelaHashEstacionamento[posicao].size();
		
		for(int i = 0; i < tamanho; i++) {
			Morador m = tabelaHashEstacionamento[posicao].get(i);
			if(m.equals(morador)) {
				tabelaHashEstacionamento[posicao].remove(i);
				System.out.println("Morador removido.");
				return;
			}
		}
		
		throw new Exception("Morador nao encontrado");
	}
	
	public void listaMoradores(int andar) throws Exception {
		
		andar -= 1;
		
		if(andar < 0 || andar > 9) {
			throw new Exception("Andar incorreto");
		}
		
		int tamanho = tabelaHashEstacionamento[andar].size();
		for(int i = 0; i < tamanho; i++) {
			Morador m = tabelaHashEstacionamento[andar].get(i);
			System.out.println(m.toString());
		}
	}
	
	
		
		
		
}
	
	
	
	
	


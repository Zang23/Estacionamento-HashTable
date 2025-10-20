package view;

import model.Morador;
import controller.Estacionamento;


public class Main {

	public static void main(String[] args) {

		Morador novoMorador = new Morador();
		Estacionamento est = new Estacionamento();
		
		
		String nomeMorador = "Venus Souza";
		novoMorador.setNomeMorador(nomeMorador);
		
		est.cadastraMorador(novoMorador);
		
		
		
		
	}

}

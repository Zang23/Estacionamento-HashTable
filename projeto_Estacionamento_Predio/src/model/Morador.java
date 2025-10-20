package model;

import java.util.Objects;

public class Morador {

	private int nApartamentoMorador;
	private String nomeMorador;
	private String modeloCarro;
	private String corCarro;
	private String placaCarro;
	
	
	public int getnApartamentoMorador() {
		return nApartamentoMorador;
	}
	public void setnApartamentoMorador(int nApartamentoMorador) {
		this.nApartamentoMorador = nApartamentoMorador;
	}
	public String getNomeMorador() {
		return nomeMorador;
	}
	public void setNomeMorador(String nomeMorador) {
		this.nomeMorador = nomeMorador;
	}
	public String getModeloCarro() {
		return modeloCarro;
	}
	public void setModeloCarro(String modeloCarro) {
		this.modeloCarro = modeloCarro;
	}
	public String getCorCarro() {
		return corCarro;
	}
	public void setCorCarro(String corCarro) {
		this.corCarro = corCarro;
	}
	public String getPlacaCarro() {
		return placaCarro;
	}
	public void setPlacaCarro(String  placaCarro) {
		this.placaCarro = placaCarro;
	}
	
	
	@Override
	public int hashCode() {
		int qtdDigitos = String.valueOf(Math.abs(getnApartamentoMorador())).length();
		int posicao = 0;
		String numeroString = String.valueOf(getnApartamentoMorador());
		
		if(qtdDigitos == 3) {
			posicao = (numeroString.charAt(0)) - 49;	
		}else {
			String primeiros = numeroString.substring(0,2);
			posicao = Integer.parseInt(primeiros) - 1;
		}
		
		return posicao;
	}
	
	
	@Override
	public boolean equals(Object obj) {
	    if (this == obj) return true;
	    if (obj == null || getClass() != obj.getClass()) return false;
	    Morador other = (Morador) obj;
	    return nApartamentoMorador == other.nApartamentoMorador
	            && Objects.equals(nomeMorador, other.nomeMorador)
	            && Objects.equals(modeloCarro, other.modeloCarro)
	            && Objects.equals(corCarro, other.corCarro)
	            && Objects.equals(placaCarro, other.placaCarro);
	}
	@Override
	public String toString() {
		return "Morador: " + getNomeMorador()
		+ "\nNumero do Apartamento: " + getnApartamentoMorador()
		+ "\nModelo do Carro: " + getModeloCarro()
		+ "\nCor do Carro: " + getCorCarro()
		+ "\nPlaca do Carro: " + getPlacaCarro();
		
	}
	
	
	
	
}

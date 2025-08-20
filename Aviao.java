package poo_atividades;

public class Aviao {
	String cor;
	String modelo;
	String tipo;
	String capacidade;
	

	public String getCor() {
		return cor;
	}
	public void setCor(String cor) {
		this.cor = cor;
	}
	public String getModelo() {
		return cor;
	}
	public void setModelo(String modelo) {
		this.modelo = modelo;
	}
	public String getTipo() {
		return tipo;
	}
	public void setTipo(String tipo) {
		this.tipo = tipo;
	}
	public String getCapacidade() {
		return capacidade;
	}
	public void setCapacidade(String capacidade) {
		this.capacidade = capacidade;
	}
	public String acelerar() {
		return "Acelerando";
	}
	public String pousar() {
		return "Pousando";
	}
	public String decolar() {
		return "Decolando";
	}
	public String abrirPorta() {
		return "Porta aberta";
		
	}

}

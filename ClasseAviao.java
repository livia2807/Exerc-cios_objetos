package Aula_20_de_agosto;

public class ClasseAviao {
	String modelo;
	int lugares;
	String cor;
	int janelas;

	public String getModelo() {
		return modelo;
	}

	public void setModelo(String modelo) {
		this.modelo = modelo;
	}

	public int getLugares() {
		return lugares;
	}

	public void setLugares(int lugares) {
		this.lugares = lugares;
	}

	public String getCor() {
		return cor;
	}

	public void setCor(String cor) {
		this.cor = cor;
	}

	public int getJanelas() {
		return janelas;
	}

	public void setJanelas(int janelas) {
		this.janelas = janelas;
	}

	public String decolar() {
		return "Decolando";
	}

	public String aterrissar() {
		return "aterrisssando";
	}

	public String acelerar() {
		return "Acelerando";
	}

	public String ligar() {
		return "Ligando";
	}

}

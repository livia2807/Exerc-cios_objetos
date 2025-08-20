package Aula_20_de_agosto;

public class ClasseAnimal {
	String animal;
	String tamanho;
	String cor;
	String alimentacao;

	public String getAnimal() {
		return animal;
	}

	public void setAnimal(String animal) {
		this.animal = animal;
	}

	public String getTamanho() {
		return tamanho;
	}

	public void setTamanho(String tamanho) {
		this.tamanho = tamanho;
	}

	public String getCor() {
		return cor;
	}

	public void setCor(String cor) {
		this.cor = cor;
	}

	public String getAlimentacao() {
		return alimentacao;
	}

	public void setAlimentacao(String alimentacao) {
		this.alimentacao = alimentacao;
	}

	public String andar() {
		return "Andando";
	}

	public String comer() {
		return "comendo";
	}

	public String emitir_som() {
		return "Emitindo som";
	}

	public String dormir() {
		return "dormindo";
	}

}

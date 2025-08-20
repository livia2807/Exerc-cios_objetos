package Aula_20_de_agosto;

public class ObjetoAnimal {

	public static void main(String[] args) {
		ClasseAnimal animal1 = new ClasseAnimal();
		ClasseAnimal animal2 = new ClasseAnimal();
		ClasseAnimal animal3 = new ClasseAnimal();
		ClasseAnimal animal4 = new ClasseAnimal();

		animal1.setAnimal("Vaca");
		animal1.setTamanho("Grande");
		animal1.setCor("Branco e preta");
		animal1.setAlimentacao("Produtos orgânicos");

		animal2.setAnimal("Cabrito");
		animal2.setTamanho("Médio");
		animal2.setCor("Bege");
		animal2.setAlimentacao("Produtos orgânicos e veganos");

		animal3.setAnimal("Cachorro");
		animal3.setTamanho("Médio");
		animal3.setCor("Preto");
		animal3.setAlimentacao("Ração");

		animal4.setAnimal("Coelho");
		animal4.setTamanho("Pequeno");
		animal4.setCor("Marrom");
		animal4.setAlimentacao("Cenoura");

		animal2.setAnimal("Galinha");
		animal2.setTamanho("Pequeno");
		animal2.setCor("Branca");
		animal2.setAlimentacao("Milho");

		System.out.println("Atributos do animal1: ");
		System.out.println(animal1.getAnimal());
		System.out.println(animal1.getTamanho());
		System.out.println(animal1.getCor());
		System.out.println(animal1.getAlimentacao());
		System.out.println(animal1.andar());
		System.out.println(animal1.comer());
		System.out.println("                                 ");

		System.out.println("Atributos do animal2: ");
		System.out.println(animal2.getAnimal());
		System.out.println(animal2.getTamanho());
		System.out.println(animal2.getCor());
		System.out.println(animal2.getAlimentacao());
		System.out.println(animal2.andar());
		System.out.println(animal2.emitir_som());
		System.out.println("                                 ");

		System.out.println("Atributos do animal3: ");
		System.out.println(animal1.getAnimal());
		System.out.println(animal1.getTamanho());
		System.out.println(animal1.getCor());
		System.out.println(animal1.getAlimentacao());
		System.out.println(animal1.dormir());
		System.out.println("                                 ");

		System.out.println("Atributos do animal4: ");
		System.out.println(animal1.getAnimal());
		System.out.println(animal1.getTamanho());
		System.out.println(animal1.getCor());
		System.out.println(animal1.getAlimentacao());
		System.out.println(animal1.andar());
		System.out.println(animal1.comer());
		System.out.println(animal1.emitir_som());
		System.out.println("                                 ");

		System.out.println("Atributos do animal5: ");
		System.out.println(animal1.getAnimal());
		System.out.println(animal1.getTamanho());
		System.out.println(animal1.getCor());
		System.out.println(animal1.getAlimentacao());
		System.out.println(animal1.andar());
		System.out.println(animal1.comer());
		System.out.println(animal1.emitir_som());
		System.out.println("                                 ");

	}

}

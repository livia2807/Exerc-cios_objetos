package Aula_20_de_agosto;

public class ObjetoAviao {

	public static void main(String[] args) {
		ClasseAviao aviao1 = new ClasseAviao();
		ClasseAviao aviao2 = new ClasseAviao();
		ClasseAviao aviao3 = new ClasseAviao();
		ClasseAviao aviao4 = new ClasseAviao();

		aviao1.setModelo("Cessna 172");
		aviao1.setLugares(4);
		aviao1.setCor("Branco");
		aviao1.setJanelas(5);

		aviao2.setModelo("Embraer 190");
		aviao2.setLugares(114);
		aviao2.setCor("Azul");
		aviao2.setJanelas(40);

		aviao3.setModelo("Boeing 737");
		aviao3.setLugares(220);
		aviao3.setCor("Branco");
		aviao3.setJanelas(30);

		aviao4.setModelo("Airbus A380");
		aviao4.setLugares(853);
		aviao4.setCor("Branco e amarelo");
		aviao4.setJanelas(32);

		System.out.println("Atributos do aviao1: ");
		System.out.println(aviao1.getModelo());
		System.out.println(aviao1.getLugares());
		System.out.println(aviao1.getCor());
		System.out.println(aviao1.getJanelas());
		System.out.println(aviao1.decolar());
		System.out.println(aviao1.aterrissar());
		System.out.println("                                 ");

		System.out.println("Atributos do aviao2: ");
		System.out.println(aviao2.getModelo());
		System.out.println(aviao2.getLugares());
		System.out.println(aviao2.getCor());
		System.out.println(aviao2.getJanelas());
		System.out.println(aviao2.ligar());
		System.out.println(aviao2.acelerar());
		System.out.println("                                 ");

		System.out.println("Atributos do aviao3: ");
		System.out.println(aviao3.getModelo());
		System.out.println(aviao3.getLugares());
		System.out.println(aviao3.getCor());
		System.out.println(aviao3.getJanelas());
		System.out.println(aviao3.decolar());
		System.out.println(aviao3.aterrissar());
		System.out.println(aviao3.acelerar());
		System.out.println(aviao3.ligar());
		System.out.println("                                 ");

		System.out.println("Atributos do aviao4: ");
		System.out.println(aviao4.getModelo());
		System.out.println(aviao4.getLugares());
		System.out.println(aviao4.getCor());
		System.out.println(aviao4.getJanelas());
		System.out.println(aviao4.decolar());
		System.out.println(aviao4.aterrissar());
		System.out.println(aviao4.acelerar());
		System.out.println(aviao4.ligar());
		System.out.println("                                 ");

	}

}

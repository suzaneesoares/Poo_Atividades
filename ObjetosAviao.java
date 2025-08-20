package poo_atividades;

public class ObjetosAviao {

	public static void main(String[] args) {
		Aviao aviao1 = new Aviao();
		Aviao aviao2 = new Aviao();
		Aviao aviao3 = new Aviao();
		Aviao aviao4 = new Aviao();
		
		aviao1.setCor("Branco");
		aviao1.setModelo("Boeing 737");
		aviao1.setTipo("Comercial");
		aviao1.setCapacidade("130 a 230 passageiros");
		
		aviao2.setCor("Preto");
		aviao2.setModelo("Airbus A380");
		aviao2.setTipo("Comercial");
		aviao2.setCapacidade("850 passageiros");
		
		aviao3.setCor("Cinza");
		aviao3.setModelo("Cessna 172");
		aviao3.setTipo("Avião leve");
		aviao3.setCapacidade("4 passageiros");
		
		aviao4.setCor("Azul");
		aviao4.setModelo("F-22 Raptor");
		aviao4.setTipo("Caça");
		aviao4.setCapacidade("1 passageiro");
		
		System.out.println("-----AVIAO1-----");
		System.out.println(aviao1.getCor());
		System.out.println(aviao1.getModelo());
		System.out.println(aviao1.getTipo());
		System.out.println(aviao1.getCapacidade());
		System.out.println(aviao1.decolar());
		
		System.out.println("-----AVIAO2-----");
		System.out.println(aviao2.getCor());
		System.out.println(aviao2.getModelo());
		System.out.println(aviao2.getTipo());
		System.out.println(aviao2.getCapacidade());
		System.out.println(aviao2.abrirPorta());
		
		System.out.println("-----AVIAO3-----");
		System.out.println(aviao3.getCor());
		System.out.println(aviao3.getModelo());
		System.out.println(aviao3.getTipo());
		System.out.println(aviao3.getCapacidade());
		System.out.println(aviao3.pousar());
		
		System.out.println("-----AVIAO4-----");
		System.out.println(aviao4.getCor());
		System.out.println(aviao4.getModelo());
		System.out.println(aviao4.getTipo());
		System.out.println(aviao4.getCapacidade());
		System.out.println(aviao4.acelerar());
		
		
	}

}

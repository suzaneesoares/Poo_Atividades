package poo_atividades;

public class ObjetosAnimal {

	public static void main(String[] args) {
		Animal animal1 = new Animal();
		Animal animal2 = new Animal();
		Animal animal3 = new Animal();
		Animal animal4 = new Animal();
		Animal animal5 = new Animal();
		
		animal1.setEspecie("Vaca");
		animal1.setSom("Mugir");
		animal1.setCor("Branco e Preto");
		animal1.setRaca("Nelore");
		
		animal2.setEspecie("Cabrito");
		animal2.setSom("Berrar");
		animal2.setCor("Bege");
		animal2.setRaca("Nubiana");
		
		animal3.setEspecie("Cachorro");
		animal3.setSom("Latir");
		animal3.setCor("Marrom");
		animal3.setRaca("Shih Tzu");
		
		animal4.setEspecie("Coelho");
		animal4.setSom("Ronrona");
		animal4.setCor("Branco");
		animal4.setRaca("Rex");
		
		animal5.setEspecie("Galinha");
		animal5.setSom("Cacarejar");
		animal5.setCor("Branco");
		animal5.setRaca("Índio gigante");
		
		System.out.println("-----ANIMAL1-----");
		System.out.println(animal1.getEspecie());
		System.out.println(animal1.getSom());
		System.out.println(animal1.getCor());
		System.out.println(animal1.getRaca());
		System.out.println(animal1.comer());
		
		System.out.println("-----ANIMAL2-----");
		System.out.println(animal2.getEspecie());
		System.out.println(animal2.getSom());
		System.out.println(animal2.getCor());
		System.out.println(animal2.getRaca());
		System.out.println(animal2.andar());
		
		System.out.println("-----ANIMAL3-----");
		System.out.println(animal3.getEspecie());
		System.out.println(animal3.getSom());
		System.out.println(animal3.getCor());
		System.out.println(animal3.getRaca());
		System.out.println(animal3.correr());
		
		System.out.println("-----ANIMAL4-----");
		System.out.println(animal4.getEspecie());
		System.out.println(animal4.getSom());
		System.out.println(animal4.getCor());
		System.out.println(animal4.getRaca());
		System.out.println(animal4.dormir());
		
		System.out.println("-----ANIMAL5-----");
		System.out.println(animal5.getEspecie());
		System.out.println(animal5.getSom());
		System.out.println(animal5.getCor());
		System.out.println(animal5.getRaca());
		System.out.println(animal5.comer());
		
		
		
		
		
		
		
	}

}

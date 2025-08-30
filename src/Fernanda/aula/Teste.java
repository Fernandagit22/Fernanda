package Fernanda.aula;

public class Teste {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Aluna pessoa1 = new Aluna("Maria", 20);
		Aluna pessoa2 = new Aluna("Maria", 20);
		 System.out.println(pessoa1.equals(pessoa2));

		 System.out.println(pessoa1.hashCode() + " | " + pessoa2.hashCode());
	}

}

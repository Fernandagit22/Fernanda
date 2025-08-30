package Fernanda.aula;

import java.util.Objects;

public class Aluna {
	private String nome;
	private int idade;
	
	//construtor padrão
	public Aluna() {
		super();
	}

	//construtor de cada 
	public Aluna(String nome, int idade) {
		super();
		this.nome = nome;
		this.idade = idade;
	}
	
	//getters e setters

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public int getIdade() {
		return idade;
	}

	public void setIdade(int idade) {
		this.idade = idade;
	}

	@Override
	public String toString() {
		return "Aluna [nome=" + nome + ", idade=" + idade + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(idade, nome);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Aluna other = (Aluna) obj;
		return idade == other.idade && Objects.equals(nome, other.nome);
	}
	
	
	
}

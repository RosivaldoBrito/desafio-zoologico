package br.com.mrtech.zoologico;

public class Animal {

	private String especie;
	private String nome;
	private double peso;
	private String[] acoes;

	public Animal(String especie, String nome, double peso, String[] acoes) {
		this.especie = especie;
		this.nome = nome;
		this.peso = peso;
		this.acoes = acoes;
	}

	public String getEspecie() {
		return especie;
	}

	public String getNome() {
		return nome;
	}

	public double getPeso() {
		return peso;
	}

	private boolean temAcao(String acaoDesejada) {
		for (int i = 0; i < acoes.length; i++) {
			if (acoes[i] != null && acoes[i].equalsIgnoreCase(acaoDesejada)) {
				return true;
			}
		}
		return false;
	}

	public void voar() {
		if (temAcao("VOAR")) {
			System.out.println(nome + " (Espécie: " + especie + ") está Voando pelo céu!");
		} else {
			System.out.println(" Erro: O animal " + nome + " não está habilitado para VOAR.");
		}
	}

	public void caminhar() {
		if (temAcao("CAMINHAR")) {
			System.out.println(nome + " está Caminhando tranquilamente!");
		} else {
			System.out.println(" Erro: O animal " + nome + " não está habilitado para CAMINHAR.");
		}
	}

	public void nadar() {
		if (temAcao("NADAR")) {
			System.out.println(nome + " está Nadando na água!");
		} else {
			System.out.println(" Erro: O animal " + nome + " não está habilitado para NADAR.");
		}
	}

	public void saltar() {
		if (temAcao("SALTAR")) {
			System.out.println(nome + " deu um grande Salto!");
		} else {
			System.out.println(" Erro: O animal " + nome + " não está habilitado para SALTAR.");
		}
	}
}
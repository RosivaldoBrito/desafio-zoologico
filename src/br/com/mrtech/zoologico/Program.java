package br.com.mrtech.zoologico;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Program {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		Animal animalCadastrado = null;

		System.out.println("  SISTEMA ZOOLOGICO - MR TECH");
		System.out.println();

		while (true) {
			try {
				System.out.println("\n--- MENU PRINCIPAL ---");
				System.out.println("1 - Cadastrar Animal");
				System.out.println("2 - Executar Ações do Animal");
				System.out.println("0 - Sair");
				System.out.print("Escolha uma opção: ");
				int opcao = sc.nextInt();

				if (opcao == 0) {
					System.out.println("Encerrando o sistema...");
					break;
				} else if (opcao == 1) {
					sc.nextLine();

					System.out.println("\n[ CADASTRO DE ANIMAL ]");
					System.out.print("Espécime (ex: Garça, Pinguim, Leão): ");
					String especie = sc.nextLine();

					System.out.print("Nome do Animal: ");
					String nome = sc.nextLine();

					System.out.print("Peso (kg): ");
					double peso = sc.nextDouble();

					System.out.print("Quantas habilidades esse animal possui? (ex: 2): ");
					int qtdAcoes = sc.nextInt();
					sc.nextLine();

					String[] acoes = new String[qtdAcoes];
					for (int i = 0; i < qtdAcoes; i++) {
						System.out.print("Digite a ação " + (i + 1) + " (VOAR, CAMINHAR, NADAR ou SALTAR): ");
						acoes[i] = sc.nextLine().toUpperCase();
					}

					animalCadastrado = new Animal(especie, nome, peso, acoes);
					System.out.println(" Animal cadastrado com sucesso!");
				} else if (opcao == 2) {
					if (animalCadastrado == null) {
						System.out.println(" Erro: Cadastre um animal primeiro (Opção 1).");
						continue;
					}

					boolean noSubMenu = true;
					while (noSubMenu) {
						System.out.println("\n--- AÇÕES PARA: " + animalCadastrado.getNome() + " ---");
						System.out.println("1 - Voar");
						System.out.println("2 - Caminhar");
						System.out.println("3 - Nadar");
						System.out.println("4 - Saltar");
						System.out.println("0 - Voltar ao Menu Principal");
						System.out.print("Escolha a ação: ");
						int acaoOpcao = sc.nextInt();

						switch (acaoOpcao) {
						case 0:
							noSubMenu = false;
							break;
						case 1:
							animalCadastrado.voar();
							break;
						case 2:
							animalCadastrado.caminhar();
							break;
						case 3:
							animalCadastrado.nadar();
							break;
						case 4:
							animalCadastrado.saltar();
							break;
						default:
							System.out.println("Opção de ação inválida.");
						}
					}
				} else {
					System.out.println("Opção inválida!");
				}

			} catch (InputMismatchException e) {
				System.out.println(" Erro de Entrada: Você digitou uma letra onde deveria ser um número!");
				sc.nextLine();
			} catch (Exception e) {
				System.out.println(" Ocorreu um erro inesperado no sistema.");
			}
		}

		sc.close();
	}
}
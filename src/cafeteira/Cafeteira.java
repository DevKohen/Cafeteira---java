package cafeteira;

import java.util.Scanner;

public class Cafeteira {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		Caracteristicas minhaCafeteira = new Caracteristicas(500, 50);

		System.out.println("----MENU-----");
		System.out.println("1- Ligar");
		System.out.println("2- Fazer café");
		System.out.println("3- Status da cafeteira");
		System.out.println("4- Adicionar café");
		System.out.println("5- Adicionar água");
		System.out.println("6-  Desligar");
		System.out.println("--------------");
		System.out.println("Digite uma opção");

		int opcao = scanner.nextInt();
		System.out.println("Opção selecionada " + opcao);

		if (opcao == 1) {
			minhaCafeteira.ligar();

		} else if (opcao == 2) {
			minhaCafeteira.fazerCafe();

		} else if (opcao == 3) {
			minhaCafeteira.getAguaCafe();

		} else if (opcao == 4) {
			Scanner gramas = new Scanner(System.in);

			System.out.println("Quantas gramas quer adicionar: ");
			int cafe = gramas.nextInt();
			minhaCafeteira.adicionarCafe(cafe);
			
			gramas.close();

		} else if (opcao == 5) {
			Scanner Ml = new Scanner(System.in);

			System.out.println("Quantos Ml quer adicionar: ");

			int agua = Ml.nextInt();

			minhaCafeteira.adicionarCafe(agua);
			Ml.close();
		} else if (opcao == 6) {
			minhaCafeteira.desligar();

		}

		scanner.close();
	}
}

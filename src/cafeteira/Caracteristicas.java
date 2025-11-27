package cafeteira;
public class Caracteristicas {

	private int agua;
	private int cafe;
	private boolean ligada;

	public Caracteristicas(int agua, int cafe) {
		this.agua = agua;
		this.cafe = cafe;
		this.ligada = false;
	}

	public Caracteristicas() {
		this.ligada = false;
	}

	public void adicionarCafe(int cafeGramas) {
		this.cafe += cafeGramas;
	}

	public void adicionarAgua(int aguaMl) {
		this.agua += aguaMl;
	}

	public void ligar() {
		if (agua > 0 && cafe > 0) {
			ligada = true;
			System.out.println("Cafeteira ligada!");
		} else {
			System.out.println("Não é possível ligar a cafeteira. Adicione água e café primeiro!");
		}
	}

	public void fazerCafe() {
		if (ligada && agua > 0 && cafe > 0) {
			System.out.println("Fazendo café...");
			agua -= 100;
			cafe -= 10;
			System.out.println("Café pronto!");
		} else {
			System.out.println("Verifique se a cafeteira está ligada e tem ingredientes.");
		}
	}

	public void desligar() {
		if (this.ligada) {
			ligada = false;
			System.out.println("Cafeteira desligada!");
		} else {
			System.out.println("Cafeteira já está desligada!");
		}
	}

	public String getStatus() {
		return ligada ? "Ligada" : "Desligada";
	}

	public void getAguaCafe() {
		System.out.println("Contem " + agua + " Mililitros de água e " + cafe + " gramas de café");

	}

	public void setAgua(int agua) {
		this.agua = agua;
	}

	public void setCafe(int cafe) {
		this.cafe = cafe;
	}

}

package bootcamp;

public class curso  extends Conteudo{
	private int cargaHoraria;
	@Override
	public double calcularXp() {
		return cargaHoraria*10;
	}
}

package bootcamp;

import java.time.LocalDate;

public class mentoria extends Conteudo{
	private LocalDate data;	
	
	@Override
	public double calcularXp() {
		return 20;
	}

	public LocalDate getData() {
		return data;
	}

	public void setData(LocalDate data) {
		this.data = data;
	}
}

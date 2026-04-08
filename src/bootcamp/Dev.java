package bootcamp;

import java.util.Set;
import java.util.HashSet;
import java.util.Iterator;

public class Dev {

    private String nome;
    private Set<Conteudo> conteudosInscritos = new HashSet<>();
    private Set<Conteudo> conteudosConcluidos = new HashSet<>();

    public void inscreverBootcamp(Bootcamp bootcamp) {
        this.conteudosInscritos.addAll(bootcamp.getConteudos());
    }

    public void progredir() {
        Iterator<Conteudo> iterator = this.conteudosInscritos.iterator();

        if (iterator.hasNext()) {
            Conteudo conteudo = iterator.next();
            this.conteudosConcluidos.add(conteudo);
            iterator.remove();        }
    }

    public double calcularTotalXp() {
        double soma = 0;

        for (Conteudo c : conteudosConcluidos) {
            soma += c.calcularXp();
        }

        return soma;
    }

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}
	public Set<Conteudo>getConteudosInscritos(){
			return conteudosInscritos;
	}
	public Set<Conteudo>getConteudosConcluidos(){
		return conteudosConcluidos;
	}
}
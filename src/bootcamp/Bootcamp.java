	package bootcamp;
	import java.util.Set;
	import java.util.HashSet;  
	public class Bootcamp{
		private String nome;
		private String descricao;
		private Set<Conteudo>conteudos = new HashSet<>();
		private Set<Dev> devsInscritos = new HashSet<>();
		
		public Set<Conteudo>getConteudos(){
			return conteudos;
		}

		public String getNome() {
			return nome;
		}

		public void setNome(String nome) {
			this.nome = nome;
		}

		public String getDescricao() {
			return descricao;
		}

		public void setDescricao(String descricao) {
			this.descricao = descricao;
		}

		public Set<Dev> getDevsInscritos() {
			return devsInscritos;
		}

		public void setDevsInscritos(Set<Dev> devsInscritos) {
			this.devsInscritos = devsInscritos;
		}
	}

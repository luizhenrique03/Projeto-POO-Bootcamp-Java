package bootcamp;

public class main {
	public static void main(String[] args) {
        curso curso1 = new curso();
        curso1.setTitulo("Java Básico");

        curso curso2 = new curso();
        curso2.setTitulo("POO com Java");

        mentoria mentoria = new mentoria();
        mentoria.setTitulo("Mentoria Java");

        Bootcamp bootcamp = new Bootcamp();
        bootcamp.getConteudos().add(curso1);
        bootcamp.getConteudos().add(curso2);
        bootcamp.getConteudos().add(mentoria);

        Dev dev = new Dev();
        dev.setNome("Luiz");

        dev.inscreverBootcamp(bootcamp);

        dev.progredir();
        dev.progredir();

        System.out.println("XP total: " + dev.calcularTotalXp());
        System.out.println("Conteúdos inscritos: " + dev.getConteudosInscritos().size());
        System.out.println("Conteúdos concluídos: " + dev.getConteudosConcluidos().size());
	}
}

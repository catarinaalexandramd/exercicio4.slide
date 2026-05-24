public class ProgramaAssociacao {

    public static void main(String[] args) {

        Curso c1 = new Curso();
        c1.setNomeCurso("Informática");
        c1.setCargaHoraria(1296);

        Aluno a1 = new Aluno();
        a1.setNome("catarina");
        a1.setIdade(18);
        a1.setCurso(c1);

        a1.exibirDados();
    }
}

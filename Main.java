public class Main {
    public static void main(String[] args) {
        try {
            // Cria o primeiro aluno
            Aluno aluno1 = new Aluno("caio roberto", 18);

            // Atualiza a idade e o curso do primeiro aluno
            aluno1.setIdade(21);
            aluno1.setCurso("Engenharia de Software");

            // Cria o segundo aluno
            Aluno aluno2 = new Aluno("cesar roberto", 24);

            // Atualiza a idade e o curso do segundo aluno
            aluno2.setIdade(20);
            aluno2.setCurso("Ciência da Computação");

            // Imprime os dados dos dois alunos
            System.out.println("--- Cadastro de Alunos ---");
            System.out.println(aluno1);
            System.out.println(aluno2);
        } 
        catch (IllegalArgumentException e) {
            System.out.println("Erro ao criar aluno: " + e.getMessage());
        }
    }
}
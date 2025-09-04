import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Turma turma = new Turma("Turma Allen");

        int opcao = 0;

        while (opcao != 7){
            System.out.println("===== OPÇÕES =====");
            System.out.println("1. Adicionar aluno");
            System.out.println("2. Lista alunos");
            System.out.println("3. Bucar alunos por matrícula");
            System.out.println("4. Remover aluno");
            System.out.println("5. Calcular média da turma");
            System.out.println("6. Buscar aluno por nome");
            System.out.println("7. Sair");

            opcao = sc.nextInt();
            sc.nextLine(); // limpar o buffer

            switch (opcao){
                case 1:
                    System.out.print("Digite o nome do aluno: ");
                    String nome = sc.nextLine();
                    System.out.print("Digite a matrícula do aluno: ");
                    int matricula = sc.nextInt();
                    System.out.print("Digite a nota do aluno: ");
                    double nota = sc.nextDouble();
                    sc.nextLine(); // limpar o buffer
                    Aluno novoAluno = new Aluno(nome, matricula, nota);
                    turma.adicionarAluno(novoAluno);
                    break;

                case 2:
                    turma.listarAlunos();
                    break;

                case 3:
                    System.out.print("Digite a matrícula do aluno: ");
                    int buscaMatricula = sc.nextInt();
                    sc.nextLine();

                    Aluno alunoEncontrado = turma.buscarAlunoPorMatricula(buscaMatricula);
                    if(alunoEncontrado != null){
                        System.out.println("Aluno encontrado: ");
                        alunoEncontrado.exibirInfo();
                    } else{
                        System.out.println("Aluno não encontrado! ");
                    }
                    break;

                case 4:
                    System.out.print("Digite a matrícula do aluno a ser removido: ");
                    int removerMatricula = sc.nextInt();
                    sc.nextLine();
                    turma.removerAluno(removerMatricula);
                    break;

                case 5:
                    double media = turma.calcularMedia();
                    System.out.printf("A média da turma é %.2f\n", media);
                    break;

                case 6:
                    System.out.print("Digite o nome do aluno a ser encotrado");
                    String buscaNome = sc.nextLine();
                    Aluno alunoNome = turma.buscarPorNome(buscaNome);
                    if(alunoNome != null){
                        System.out.print("Aluno encontrado: ");
                        alunoNome.exibirInfo();

                    }else{
                        System.out.println("Aluno não encontrado! ");
                    }
                    break;

                case 7:
                    System.out.println("Saindo do sistema...");
                    break;

                default:
                    System.out.println("Opção inválida!");
                    break;
            }
        }
        sc.close();

    }
}
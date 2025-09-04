import java.util.ArrayList;
import java.util.Iterator;

public class Turma {
    private String nomeTurma;
    private ArrayList<Aluno> alunos;


    public Turma(String nomeTurma){
        this.nomeTurma = nomeTurma;
        this.alunos = new ArrayList<>();
    }

    public void adicionarAluno(Aluno aluno){
        this.alunos.add(aluno);
        System.out.println("Aluno " + aluno.getNome() + " adicionado!");
    }

    public void listarAlunos(){
        if(alunos.isEmpty()){
            System.out.println("Não há alunos matriculados! ");
            return;
        }
        System.out.println("--- Alunos ---");
        for(Aluno aluno : alunos){
            aluno.exibirInfo();
        }

    }

    public Aluno buscarAlunoPorMatricula(int matricula){
        for(Aluno aluno : alunos){
            if(aluno.getMatricula() == matricula){
                return aluno;
            }
        }
        return null;
    }

    public void removerAluno(int matricula) {
        // 1. Obtenha o iterator da lista
        Iterator<Aluno> iterator = alunos.iterator();
        boolean encontrado = false;

        // 2. Percorra a lista usando o iterator
        while (iterator.hasNext()) {
            // 3. Obtenha o próximo aluno
            Aluno aluno = iterator.next();

            // 4. Verifique a condição
            if (aluno.getMatricula() == matricula) {
                // 5. Use o método remove() do PRÓPRIO ITERATOR
                iterator.remove();
                encontrado = true;
                System.out.println("Aluno removido com sucesso.");
                break; // Interrompe o loop, pois a matrícula é única
            }
        }

        if (!encontrado) {
            System.out.println("Aluno com matrícula " + matricula + " não encontrado.");
        }
    }

    public double calcularMedia(){
        if(alunos.isEmpty()){
            return 0.0;
        }

        double somaDasNotas = 0;

        for (Aluno aluno : alunos){
            somaDasNotas += aluno.getNota();
        }

        return somaDasNotas / alunos.size();
    }



}

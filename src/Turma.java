import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;

public class Turma {
    private String nomeTurma;
    private ArrayList<Aluno> alunos;
    private ArrayList<Double> notas;


    public Turma(String nomeTurma){
        this.nomeTurma = nomeTurma;
        this.alunos = new ArrayList<>();
        this.notas = new ArrayList<>();
    }

    public void adicionarAluno(Aluno novoAluno){
        for(Aluno alunoExistente : this.alunos){
            if(alunoExistente.getMatricula() == novoAluno.getMatricula()){
                System.out.println("Já existe um aluno com essa matrícula! ");
                return;
            }
        }
        this.alunos.add(novoAluno);
        for(Aluno aluno: alunos){
            this.notas.add(aluno.getNota());
        }
        System.out.println("Aluno " + novoAluno.getNome() + " adicionado com sucesso!");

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

    public Aluno buscarPorNome(String nome){
        for(Aluno aluno: alunos){
            if(Objects.equals(aluno.getNome(), nome)){
                return aluno;
            }
        }
        return null;
    }

    public void removerAluno(int matricula) {

        Iterator<Aluno> iterator = alunos.iterator();
        boolean encontrado = false;


        while (iterator.hasNext()) {
            Aluno aluno = iterator.next();
            if (aluno.getMatricula() == matricula) {
                iterator.remove();
                encontrado = true;
                System.out.println("Aluno removido com sucesso.");
                break;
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

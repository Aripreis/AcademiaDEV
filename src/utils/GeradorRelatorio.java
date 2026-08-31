package utils;

import model.Course;
import model.CourseStatus;
import model.DifficultyLevel;
import model.Enrollment;
import model.Student;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

public class GeradorRelatorio {
    private final GerenciadorCatalogo catalogo;
    private final GerenciadorUser usuarios;
    private final Matricula matriculas;

    public GeradorRelatorio(GerenciadorCatalogo catalogo, GerenciadorUser usuarios, Matricula matriculas) {
        this.catalogo = catalogo;
        this.usuarios = usuarios;
        this.matriculas = matriculas;
    }

    // 1. Lista de cursos por difficultyLevel, ordenada alfabeticamente pelo title
    public List<Course> cursosPorDificuldade(DifficultyLevel level) {
        List<Course> resultado = catalogo.getCatalogo().values().stream()
                .filter(c -> c.getDifficultyLevel() == level)
                .sorted(Comparator.comparing(Course::getTitle))
                .collect(Collectors.toList());

        System.out.println("\n--- Cursos nível " + level + " (ordem alfabética) ---");
        if (resultado.isEmpty()) {
            System.out.println("Nenhum curso encontrado para este nível.");
        } else {
            resultado.forEach(c -> System.out.println("  - " + c.getTitle() + " (" + c.getStatus() + ")"));
        }
        return resultado;
    }

    // 2. Relação de instrutores únicos de cursos ACTIVE
    public Set<String> instrutoresUnicos() {
        Set<String> instrutores = catalogo.getCatalogo().values().stream()
                .filter(c -> c.getStatus() == CourseStatus.ACTIVE)
                .map(Course::getInstructorName)
                .collect(Collectors.toSet());

        System.out.println("\n--- Instrutores Únicos (Cursos Ativos) ---");
        instrutores.forEach(i -> System.out.println("  - " + i));
        return instrutores;
    }

    // 3. Agrupamento de alunos por subscriptionPlan
    public Map<String, List<Student>> alunosPorPlano() {
        Map<String, List<Student>> agrupamento = usuarios.getStudents().stream()
                .collect(Collectors.groupingBy(s -> s.getSubscriptionPlan().getPlanName()));

        System.out.println("\n--- Alunos por Plano de Assinatura ---");
        agrupamento.forEach((plano, alunos) -> {
            System.out.println("  Plano " + plano + ":");
            alunos.forEach(a -> System.out.println("    - " + a.getName() + " (" + a.getEmail() + ")"));
        });
        return agrupamento;
    }

    // 4. Média geral de progresso de todas as matrículas
    public double mediaGeralProgresso() {
        double media = matriculas.getAllEnrollments().stream()
                .mapToInt(Enrollment::getProgress)
                .average()
                .orElse(0.0);

        System.out.printf("\n--- Média Geral de Progresso: %.2f%% ---\n", media);
        return media;
    }

    // 5. Aluno com maior número de matrículas ativas (retorna Optional<Student>)
    public Optional<Student> alunoMaisMatriculas() {
        Optional<Student> resultado = usuarios.getStudents().stream()
                .max(Comparator.comparingLong(s -> matriculas.contarMatriculasAtivas(s)));

        System.out.println("\n--- Aluno com Mais Matrículas ---");
        resultado.ifPresentOrElse(
                s -> System.out.println("  " + s.getName() + " - " + matriculas.contarMatriculasAtivas(s) + " matrículas"),
                () -> System.out.println("  Nenhum aluno encontrado.")
        );
        return resultado;
    }

    // Menu para selecionar relatório
    public void menuRelatorios(java.util.Scanner leitor) {
        int opcao;
        do {
            System.out.println("\n===== RELATÓRIOS E ANÁLISES =====");
            System.out.println("1. Cursos por nível de dificuldade");
            System.out.println("2. Instrutores únicos (cursos ativos)");
            System.out.println("3. Alunos agrupados por plano");
            System.out.println("4. Média geral de progresso");
            System.out.println("5. Aluno com mais matrículas");
            System.out.println("0. Voltar");
            System.out.print("Escolha: ");

            opcao = leitor.nextInt();
            leitor.nextLine();

            switch (opcao) {
                case 1:
                    System.out.println("Selecione o nível:");
                    System.out.println("1. BEGINNER  2. INTERMEDIATE  3. ADVANCED");
                    int nivel = leitor.nextInt();
                    leitor.nextLine();
                    DifficultyLevel[] niveis = DifficultyLevel.values();
                    if (nivel >= 1 && nivel <= 3) {
                        cursosPorDificuldade(niveis[nivel - 1]);
                    } else {
                        System.out.println("Opção inválida.");
                    }
                    break;
                case 2:
                    instrutoresUnicos();
                    break;
                case 3:
                    alunosPorPlano();
                    break;
                case 4:
                    mediaGeralProgresso();
                    break;
                case 5:
                    alunoMaisMatriculas();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        } while (opcao != 0);
    }
}

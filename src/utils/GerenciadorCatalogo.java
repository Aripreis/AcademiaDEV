package utils;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import model.Course;
import model.CourseStatus;

public class GerenciadorCatalogo {
    private final Map<String, Course> catalogo;

    public GerenciadorCatalogo() {
        this.catalogo = new HashMap<>();
    }

    public Map<String, Course> getCatalogo() {
        return catalogo;
    }

    public Course getCurso(String title) {
        return catalogo.get(title);
    }

    public void adicionarCurso(Course newCourse) {
        catalogo.put(newCourse.getTitle(), newCourse);
    }

    public void consultarCatalogo() {
        System.out.println("\n--- Lista de Cursos Ativos ---");

        List<Course> ativos = new ArrayList<>();
        for (Course curso : catalogo.values()) {
            if (curso.getStatus() == CourseStatus.ACTIVE) {
                ativos.add(curso);
            }
        }

        if (ativos.isEmpty()) {
            System.out.println("Nenhum curso ativo encontrado.");
            return;
        }

        for (Course curso : ativos) {
            System.out.printf("Nome: %s\n", curso.getTitle());
            System.out.printf("Descrição: %s\n", curso.getDescription());
            System.out.printf("Instrutor: %s\n", curso.getInstructorName());
            System.out.printf("Duração: %d horas\n", curso.getDurationInHours());
            System.out.printf("Dificuldade: %s\n", curso.getDifficultyLevel());
            System.out.printf("Status: %s\n", curso.getStatus());
            System.out.println("-------------------------");
        }
    }

    public void gerenciarStatus(Scanner leitor) {
        System.out.println("\n--- Gerenciar Status de Curso ---");
        System.out.println("Cursos disponíveis:");

        int i = 1;
        List<Course> listaCursos = new ArrayList<>(catalogo.values());
        for (Course c : listaCursos) {
            System.out.printf("  %d. %s [%s]\n", i++, c.getTitle(), c.getStatus());
        }

        System.out.print("Escolha o número do curso: ");
        int escolha = leitor.nextInt();
        leitor.nextLine();

        if (escolha < 1 || escolha > listaCursos.size()) {
            System.out.println("Opção inválida.");
            return;
        }

        Course cursoEncontrado = listaCursos.get(escolha - 1);

        System.out.println("Curso encontrado: " + cursoEncontrado.getTitle());
        System.out.println("Status atual: " + cursoEncontrado.getStatus());

        if (cursoEncontrado.getStatus() == CourseStatus.ACTIVE) {
            cursoEncontrado.setStatus(CourseStatus.INACTIVE);
            System.out.println("Status alterado para: INACTIVE");
        } else {
            cursoEncontrado.setStatus(CourseStatus.ACTIVE);
            System.out.println("Status alterado para: ACTIVE");
        }
    }

    public void listarTodosCursos() {
        System.out.println("\n--- Todos os Cursos ---");
        int i = 1;
        for (Course curso : catalogo.values()) {
            System.out.printf("  %d. %s [%s] - %s\n", i++,
                    curso.getTitle(), curso.getStatus(), curso.getDifficultyLevel());
        }
    }
}
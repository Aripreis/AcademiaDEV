package utils;

import model.Admin;
import model.BasicPlan;
import model.Course;
import model.CourseStatus;
import model.DifficultyLevel;
import model.PremiumPlan;
import model.Student;

public class InitialData {

    public static void init(GerenciadorCatalogo catalogo, GerenciadorUser usuarios, Matricula matriculas) {
        // ==================== CURSOS ====================
        Course c1 = new Course("Lógica de Programação e Algoritmos",
                "Curso introdutório sobre lógica de programação e algoritmos fundamentais.",
                "Ana Silva", 40, DifficultyLevel.BEGINNER, CourseStatus.ACTIVE);

        Course c2 = new Course("Desenvolvimento Frontend",
                "Aprenda HTML, CSS e JavaScript para criar interfaces web modernas.",
                "Marcos Costa", 60, DifficultyLevel.INTERMEDIATE, CourseStatus.ACTIVE);

        Course c3 = new Course("Arquitetura de Microsserviços",
                "Domine a arquitetura de microsserviços com Spring Boot e Docker.",
                "Juliana Mendes", 80, DifficultyLevel.ADVANCED, CourseStatus.ACTIVE);

        Course c4 = new Course("Fundamentos de UI/UX",
                "Conceitos fundamentais de design de interfaces e experiência do usuário.",
                "Roberto Almeida", 30, DifficultyLevel.BEGINNER, CourseStatus.INACTIVE);

        Course c5 = new Course("Modelagem de Dados",
                "Aprenda a modelar bancos de dados relacionais e NoSQL.",
                "Carla Oliveira", 50, DifficultyLevel.INTERMEDIATE, CourseStatus.ACTIVE);

        Course c6 = new Course("Programação Orientada a Objetos com Java",
                "Domine os pilares da POO utilizando a linguagem Java.",
                "Ana Silva", 55, DifficultyLevel.BEGINNER, CourseStatus.ACTIVE);

        Course c7 = new Course("DevOps e CI/CD",
                "Pipeline de integração e entrega contínua com Jenkins e GitLab.",
                "Marcos Costa", 70, DifficultyLevel.ADVANCED, CourseStatus.ACTIVE);

        catalogo.adicionarCurso(c1);
        catalogo.adicionarCurso(c2);
        catalogo.adicionarCurso(c3);
        catalogo.adicionarCurso(c4);
        catalogo.adicionarCurso(c5);
        catalogo.adicionarCurso(c6);
        catalogo.adicionarCurso(c7);

        // ==================== ADMINS ====================
        Admin admin1 = new Admin("Carlos Administrador", "admin@academiadev.com");
        Admin admin2 = new Admin("Maria Gestora", "maria.admin@academiadev.com");

        usuarios.adicionarUsuario(admin1);
        usuarios.adicionarUsuario(admin2);

        // ==================== STUDENTS ====================
        Student s1 = new Student("João Pedro", "joao@email.com", new BasicPlan());
        Student s2 = new Student("Maria Clara", "maria@email.com", new PremiumPlan());
        Student s3 = new Student("Lucas Santos", "lucas@email.com", new BasicPlan());
        Student s4 = new Student("Ana Beatriz", "ana@email.com", new PremiumPlan());
        Student s5 = new Student("Pedro Henrique", "pedro@email.com", new BasicPlan());

        usuarios.adicionarUsuario(s1);
        usuarios.adicionarUsuario(s2);
        usuarios.adicionarUsuario(s3);
        usuarios.adicionarUsuario(s4);
        usuarios.adicionarUsuario(s5);

        // ==================== MATRÍCULAS INICIAIS ====================
        try {
            // João (Basic) - 2 matrículas
            matriculas.matricular(s1, c1);
            matriculas.matricular(s1, c2);

            // Maria (Premium) - 3 matrículas
            matriculas.matricular(s2, c1);
            matriculas.matricular(s2, c3);
            matriculas.matricular(s2, c5);

            // Lucas (Basic) - 1 matrícula
            matriculas.matricular(s3, c6);

            // Ana (Premium) - 4 matrículas
            matriculas.matricular(s4, c1);
            matriculas.matricular(s4, c2);
            matriculas.matricular(s4, c3);
            matriculas.matricular(s4, c7);

            // Atualizar alguns progressos
            matriculas.atualizarProgresso(s1, c1, 75);
            matriculas.atualizarProgresso(s2, c1, 100);
            matriculas.atualizarProgresso(s2, c3, 45);
            matriculas.atualizarProgresso(s4, c1, 60);
            matriculas.atualizarProgresso(s4, c2, 30);
        } catch (Exception e) {
            System.out.println("Erro ao carregar dados iniciais: " + e.getMessage());
        }

        System.out.println("\n✓ Dados iniciais carregados com sucesso!");
        System.out.printf("  Cursos: %d | Usuários: %d | Matrículas: %d\n",
                catalogo.getCatalogo().size(),
                usuarios.getUsuarios().size(),
                matriculas.getAllEnrollments().size());
    }
}

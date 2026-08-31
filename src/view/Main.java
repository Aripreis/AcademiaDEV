package view;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import exception.EnrollmentException;
import model.Admin;
import model.Course;
import model.CourseStatus;
import model.Enrollment;
import model.Student;
import model.User;
import utils.GeradorRelatorio;
import utils.GenericCsvExporter;
import utils.GerenciadorCatalogo;
import utils.GerenciadorUser;
import utils.InitialData;
import utils.Matricula;
import utils.Tickets;

public class Main {

    private static final Scanner leitor = new Scanner(System.in);
    private static final GerenciadorCatalogo catalogo = new GerenciadorCatalogo();
    private static final GerenciadorUser usuarios = new GerenciadorUser();
    private static final Matricula matriculas = new Matricula();
    private static final Tickets tickets = new Tickets();
    private static GeradorRelatorio relatorios;

    public static void main(String[] args) {
        // Carregar dados iniciais
        InitialData.init(catalogo, usuarios, matriculas);
        relatorios = new GeradorRelatorio(catalogo, usuarios, matriculas);

        System.out.println("\n========================================");
        System.out.println("   Bem-vindo à plataforma AcademiaDev!");
        System.out.println("========================================");

        int opcao;
        do {
            System.out.println("\n===== MENU PRINCIPAL =====");
            System.out.println("1. Fazer Login");
            System.out.println("2. Consultar Catálogo de Cursos (sem login)");
            System.out.println("0. Sair");
            System.out.print("Escolha: ");

            opcao = lerInteiro();

            switch (opcao) {
                case 1:
                    fazerLogin();
                    break;
                case 2:
                    catalogo.consultarCatalogo();
                    break;
                case 0:
                    System.out.println("\nObrigado por usar a AcademiaDev! Até logo.");
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        } while (opcao != 0);

        leitor.close();
    }

    // ==================== AUTENTICAÇÃO ====================

    private static void fazerLogin() {
        System.out.print("\nDigite seu email: ");
        String email = leitor.nextLine();

        User usuario = usuarios.login(email);
        if (usuario == null) {
            return;
        }

        System.out.println("\nBem-vindo(a), " + usuario.getName() + "!");

        if (usuario instanceof Admin) {
            menuAdmin((Admin) usuario);
        } else if (usuario instanceof Student) {
            menuStudent((Student) usuario);
        }
    }

    // ==================== MENU ADMIN ====================

    private static void menuAdmin(Admin admin) {
        int opcao;
        do {
            System.out.println("\n===== MENU DO ADMINISTRADOR =====");
            System.out.println("1. Consultar Catálogo de Cursos");
            System.out.println("2. Gerenciar Status de Cursos (ativar/inativar)");
            System.out.println("3. Gerenciar Planos de Alunos");
            System.out.println("4. Atender Tickets de Suporte");
            System.out.println("5. Gerar Relatórios e Análises");
            System.out.println("6. Exportar Dados (CSV)");
            System.out.println("7. Abrir Ticket de Suporte");
            System.out.println("0. Logout");
            System.out.print("Escolha: ");

            opcao = lerInteiro();

            switch (opcao) {
                case 1:
                    catalogo.consultarCatalogo();
                    break;
                case 2:
                    catalogo.gerenciarStatus(leitor);
                    break;
                case 3:
                    usuarios.gerenciarPlano(leitor);
                    break;
                case 4:
                    tickets.processarTicket();
                    break;
                case 5:
                    relatorios.menuRelatorios(leitor);
                    break;
                case 6:
                    menuExportarCsv();
                    break;
                case 7:
                    tickets.abrirTicket(leitor, admin);
                    break;
                case 0:
                    System.out.println("Logout realizado.");
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        } while (opcao != 0);
    }

    // ==================== MENU STUDENT ====================

    private static void menuStudent(Student student) {
        int opcao;
        do {
            System.out.println("\n===== MENU DO ALUNO =====");
            System.out.println("1. Consultar Catálogo de Cursos");
            System.out.println("2. Matricular-se em Curso");
            System.out.println("3. Consultar Minhas Matrículas");
            System.out.println("4. Atualizar Progresso");
            System.out.println("5. Cancelar Matrícula");
            System.out.println("6. Abrir Ticket de Suporte");
            System.out.println("0. Logout");
            System.out.print("Escolha: ");

            opcao = lerInteiro();

            switch (opcao) {
                case 1:
                    catalogo.consultarCatalogo();
                    break;
                case 2:
                    matricularAluno(student);
                    break;
                case 3:
                    consultarMatriculas(student);
                    break;
                case 4:
                    atualizarProgresso(student);
                    break;
                case 5:
                    cancelarMatricula(student);
                    break;
                case 6:
                    tickets.abrirTicket(leitor, student);
                    break;
                case 0:
                    System.out.println("Logout realizado.");
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        } while (opcao != 0);
    }

    // ==================== OPERAÇÕES DO ALUNO ====================

    private static void matricularAluno(Student student) {
        System.out.println("\n--- Cursos Disponíveis para Matrícula ---");
        List<Course> cursosAtivos = new ArrayList<>();
        int i = 1;
        for (Course c : catalogo.getCatalogo().values()) {
            if (c.getStatus() == CourseStatus.ACTIVE) {
                cursosAtivos.add(c);
                System.out.printf("  %d. %s (%s - %dh)\n", i++,
                        c.getTitle(), c.getDifficultyLevel(), c.getDurationInHours());
            }
        }

        if (cursosAtivos.isEmpty()) {
            System.out.println("Nenhum curso ativo disponível.");
            return;
        }

        System.out.print("Escolha o número do curso: ");
        int escolha = lerInteiro();

        if (escolha < 1 || escolha > cursosAtivos.size()) {
            System.out.println("Opção inválida.");
            return;
        }

        Course cursoEscolhido = cursosAtivos.get(escolha - 1);

        try {
            matriculas.matricular(student, cursoEscolhido);
        } catch (EnrollmentException e) {
            System.out.println("\n⚠ Erro de matrícula: " + e.getMessage());
        }
    }

    private static void consultarMatriculas(Student student) {
        List<Enrollment> minhasMatriculas = matriculas.getEnrollments(student);

        System.out.println("\n--- Minhas Matrículas ---");
        if (minhasMatriculas.isEmpty()) {
            System.out.println("Você não está matriculado em nenhum curso.");
            return;
        }

        int i = 1;
        for (Enrollment e : minhasMatriculas) {
            System.out.printf("  %d. %s\n", i++, e.toString());
        }

        System.out.printf("\nPlano atual: %s | Matrículas: %d/%s\n",
                student.getSubscriptionPlan().getPlanName(),
                minhasMatriculas.size(),
                student.getSubscriptionPlan().getMaxEnrollments() == Integer.MAX_VALUE
                        ? "∞" : String.valueOf(student.getSubscriptionPlan().getMaxEnrollments()));
    }

    private static void atualizarProgresso(Student student) {
        List<Enrollment> minhasMatriculas = matriculas.getEnrollments(student);

        if (minhasMatriculas.isEmpty()) {
            System.out.println("Você não está matriculado em nenhum curso.");
            return;
        }

        System.out.println("\n--- Atualizar Progresso ---");
        int i = 1;
        for (Enrollment e : minhasMatriculas) {
            System.out.printf("  %d. %s [%d%%]\n", i++, e.getCourse().getTitle(), e.getProgress());
        }

        System.out.print("Escolha o curso: ");
        int escolha = lerInteiro();

        if (escolha < 1 || escolha > minhasMatriculas.size()) {
            System.out.println("Opção inválida.");
            return;
        }

        System.out.print("Novo progresso (0 a 100): ");
        int progresso = lerInteiro();

        try {
            Enrollment enrollment = minhasMatriculas.get(escolha - 1);
            matriculas.atualizarProgresso(student, enrollment.getCourse(), progresso);
        } catch (IllegalArgumentException e) {
            System.out.println("⚠ Erro: " + e.getMessage());
        }
    }

    private static void cancelarMatricula(Student student) {
        List<Enrollment> minhasMatriculas = matriculas.getEnrollments(student);

        if (minhasMatriculas.isEmpty()) {
            System.out.println("Você não está matriculado em nenhum curso.");
            return;
        }

        System.out.println("\n--- Cancelar Matrícula ---");
        int i = 1;
        for (Enrollment e : minhasMatriculas) {
            System.out.printf("  %d. %s [%d%%]\n", i++, e.getCourse().getTitle(), e.getProgress());
        }

        System.out.print("Escolha o curso para cancelar: ");
        int escolha = lerInteiro();

        if (escolha < 1 || escolha > minhasMatriculas.size()) {
            System.out.println("Opção inválida.");
            return;
        }

        Enrollment enrollment = minhasMatriculas.get(escolha - 1);
        matriculas.cancelarMatricula(student, enrollment.getCourse());
    }

    // ==================== EXPORTAÇÃO CSV ====================

    private static void menuExportarCsv() {
        System.out.println("\n--- Exportar Dados para CSV ---");
        System.out.println("1. Exportar Cursos");
        System.out.println("2. Exportar Alunos");
        System.out.println("3. Exportar Matrículas");
        System.out.print("Escolha: ");

        int opcao = lerInteiro();

        switch (opcao) {
            case 1:
                GenericCsvExporter.exportarInterativo(leitor,
                        new ArrayList<>(catalogo.getCatalogo().values()), "Cursos");
                break;
            case 2:
                GenericCsvExporter.exportarInterativo(leitor,
                        new ArrayList<>(usuarios.getStudents()), "Alunos");
                break;
            case 3:
                GenericCsvExporter.exportarInterativo(leitor,
                        matriculas.getAllEnrollments(), "Matrículas");
                break;
            default:
                System.out.println("Opção inválida.");
        }
    }

    // ==================== UTILITÁRIOS ====================

    private static int lerInteiro() {
        try {
            int valor = leitor.nextInt();
            leitor.nextLine();
            return valor;
        } catch (Exception e) {
            leitor.nextLine();
            return -1;
        }
    }
}

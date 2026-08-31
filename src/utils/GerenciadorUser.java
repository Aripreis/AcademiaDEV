package utils;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import model.Admin;
import model.BasicPlan;
import model.PremiumPlan;
import model.Student;
import model.SubscriptionPlan;
import model.User;

public class GerenciadorUser {
    private final Map<String, User> usuarios;

    public GerenciadorUser() {
        this.usuarios = new HashMap<>();
    }

    public void adicionarUsuario(User usuario) {
        usuarios.put(usuario.getEmail(), usuario);
    }

    public User login(String email) {
        User usuario = usuarios.get(email);
        if (usuario == null) {
            System.out.println("Usuário não encontrado com o email: " + email);
        }
        return usuario;
    }

    public void alterarPlano(Student student, SubscriptionPlan novoPlano) {
        student.setSubscriptionPlan(novoPlano);
        System.out.println("Plano do aluno '" + student.getName()
                + "' alterado para: " + novoPlano.getPlanName());
    }

    public List<Student> getStudents() {
        return usuarios.values().stream()
                .filter(u -> u instanceof Student)
                .map(u -> (Student) u)
                .collect(Collectors.toList());
    }

    public List<Admin> getAdmins() {
        return usuarios.values().stream()
                .filter(u -> u instanceof Admin)
                .map(u -> (Admin) u)
                .collect(Collectors.toList());
    }

    public Map<String, User> getUsuarios() {
        return usuarios;
    }

    public void listarStudents() {
        System.out.println("\n--- Lista de Alunos ---");
        List<Student> students = getStudents();
        if (students.isEmpty()) {
            System.out.println("Nenhum aluno cadastrado.");
            return;
        }
        int i = 1;
        for (Student s : students) {
            System.out.printf("  %d. %s (%s) - Plano: %s\n", i++,
                    s.getName(), s.getEmail(), s.getSubscriptionPlan().getPlanName());
        }
    }

    public void gerenciarPlano(java.util.Scanner leitor) {
        List<Student> students = getStudents();
        if (students.isEmpty()) {
            System.out.println("Nenhum aluno cadastrado.");
            return;
        }

        System.out.println("\n--- Gerenciar Plano de Aluno ---");
        int i = 1;
        for (Student s : students) {
            System.out.printf("  %d. %s - Plano atual: %s\n", i++,
                    s.getName(), s.getSubscriptionPlan().getPlanName());
        }

        System.out.print("Escolha o número do aluno: ");
        int escolha = leitor.nextInt();
        leitor.nextLine();

        if (escolha < 1 || escolha > students.size()) {
            System.out.println("Opção inválida.");
            return;
        }

        Student student = students.get(escolha - 1);
        System.out.println("Plano atual: " + student.getSubscriptionPlan().getPlanName());
        System.out.println("1. BasicPlan (máx. 3 cursos)");
        System.out.println("2. PremiumPlan (ilimitado)");
        System.out.print("Escolha o novo plano: ");
        int plano = leitor.nextInt();
        leitor.nextLine();

        switch (plano) {
            case 1:
                alterarPlano(student, new BasicPlan());
                break;
            case 2:
                alterarPlano(student, new PremiumPlan());
                break;
            default:
                System.out.println("Opção inválida.");
        }
    }
}

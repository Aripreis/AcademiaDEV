package utils;

import exception.EnrollmentException;
import model.Course;
import model.CourseStatus;
import model.Enrollment;
import model.Student;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Matricula {
    private final List<Enrollment> enrollments;

    public Matricula() {
        this.enrollments = new ArrayList<>();
    }

    public void matricular(Student student, Course course) {
        // Verificar se o curso está ativo
        if (course.getStatus() != CourseStatus.ACTIVE) {
            throw new EnrollmentException("Não é possível matricular-se no curso '" + course.getTitle()
                    + "': o curso está INATIVO.");
        }

        // Verificar se já está matriculado
        boolean jaMatriculado = enrollments.stream()
                .anyMatch(e -> e.getStudent().getEmail().equals(student.getEmail())
                        && e.getCourse().getTitle().equals(course.getTitle()));
        if (jaMatriculado) {
            throw new EnrollmentException("O aluno '" + student.getName()
                    + "' já está matriculado no curso '" + course.getTitle() + "'.");
        }

        // Verificar limite do plano
        long matriculasAtivas = contarMatriculasAtivas(student);
        int limite = student.getSubscriptionPlan().getMaxEnrollments();
        if (matriculasAtivas >= limite) {
            throw new EnrollmentException("O aluno '" + student.getName()
                    + "' atingiu o limite de " + limite + " matrículas do plano "
                    + student.getSubscriptionPlan().getPlanName() + ".");
        }

        Enrollment enrollment = new Enrollment(student, course);
        enrollments.add(enrollment);
        System.out.println("Matrícula realizada com sucesso: " + student.getName()
                + " -> " + course.getTitle());
    }

    public void cancelarMatricula(Student student, Course course) {
        Enrollment enrollment = enrollments.stream()
                .filter(e -> e.getStudent().getEmail().equals(student.getEmail())
                        && e.getCourse().getTitle().equals(course.getTitle()))
                .findFirst()
                .orElse(null);

        if (enrollment == null) {
            System.out.println("Matrícula não encontrada.");
            return;
        }

        enrollments.remove(enrollment);
        System.out.println("Matrícula cancelada com sucesso: " + student.getName()
                + " -> " + course.getTitle());
    }

    public void atualizarProgresso(Student student, Course course, int novoProgresso) {
        Enrollment enrollment = enrollments.stream()
                .filter(e -> e.getStudent().getEmail().equals(student.getEmail())
                        && e.getCourse().getTitle().equals(course.getTitle()))
                .findFirst()
                .orElse(null);

        if (enrollment == null) {
            System.out.println("Matrícula não encontrada.");
            return;
        }

        enrollment.setProgress(novoProgresso);
        System.out.println("Progresso atualizado: " + course.getTitle() + " -> " + novoProgresso + "%");
    }

    public List<Enrollment> getEnrollments(Student student) {
        return enrollments.stream()
                .filter(e -> e.getStudent().getEmail().equals(student.getEmail()))
                .collect(Collectors.toList());
    }

    public long contarMatriculasAtivas(Student student) {
        return enrollments.stream()
                .filter(e -> e.getStudent().getEmail().equals(student.getEmail()))
                .count();
    }

    public List<Enrollment> getAllEnrollments() {
        return enrollments;
    }
}

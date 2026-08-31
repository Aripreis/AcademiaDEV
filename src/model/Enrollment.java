package model;

import java.time.LocalDateTime;

public class Enrollment {
    private Student student;
    private Course course;
    private int progress;
    private LocalDateTime enrolledAt;

    public Enrollment(Student student, Course course) {
        this.student = student;
        this.course = course;
        this.progress = 0;
        this.enrolledAt = LocalDateTime.now();
    }

    public Student getStudent() { return student; }
    public Course getCourse() { return course; }

    public int getProgress() { return progress; }

    public void setProgress(int progress) {
        if (progress < 0 || progress > 100) {
            throw new IllegalArgumentException("O progresso deve estar entre 0 e 100.");
        }
        this.progress = progress;
    }

    public LocalDateTime getEnrolledAt() { return enrolledAt; }

    @Override
    public String toString() {
        return String.format("Curso: %s | Progresso: %d%% | Data: %s",
                course.getTitle(), progress, enrolledAt.toLocalDate());
    }
}

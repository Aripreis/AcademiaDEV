package model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class SupportTicket {
    private final String title;
    private final String message;
    private final User createdBy;
    private final LocalDateTime createdAt;

    public SupportTicket(String title, String message, User createdBy) {
        this.title = title;
        this.message = message;
        this.createdBy = createdBy;
        this.createdAt = LocalDateTime.now();
    }

    public String getTitle() { return title; }
    public String getMessage() { return message; }
    public User getCreatedBy() { return createdBy; }
    public LocalDateTime getCreatedAt() { return createdAt; }

    @Override
    public String toString() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        return String.format("[Ticket] %s | Por: %s | Em: %s\nMensagem: %s",
                title, createdBy.getName(), createdAt.format(fmt), message);
    }
}

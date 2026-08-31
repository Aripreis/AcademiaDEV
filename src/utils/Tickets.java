package utils;

import model.SupportTicket;
import model.User;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class Tickets {
    private final Queue<SupportTicket> fila;

    public Tickets() {
        this.fila = new LinkedList<>();
    }

    public void abrirTicket(SupportTicket ticket) {
        fila.add(ticket);
        System.out.println("Ticket criado com sucesso e adicionado à fila de atendimento.");
    }

    public void abrirTicket(Scanner leitor, User usuario) {
        System.out.print("Título do ticket: ");
        String titulo = leitor.nextLine();
        System.out.print("Mensagem: ");
        String mensagem = leitor.nextLine();

        SupportTicket ticket = new SupportTicket(titulo, mensagem, usuario);
        abrirTicket(ticket);
    }

    public SupportTicket processarTicket() {
        if (fila.isEmpty()) {
            System.out.println("Não há tickets na fila de atendimento.");
            return null;
        }
        SupportTicket ticket = fila.poll();
        System.out.println("\n--- Ticket Processado ---");
        System.out.println(ticket);
        System.out.println("Tickets restantes na fila: " + fila.size());
        return ticket;
    }

    public boolean temTickets() {
        return !fila.isEmpty();
    }

    public int tamanhoFila() {
        return fila.size();
    }
}

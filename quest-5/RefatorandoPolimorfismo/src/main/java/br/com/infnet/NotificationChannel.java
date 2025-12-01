package br.com.infnet;

// Interface comum para todos os canais
public interface NotificationChannel {
    void send(String message);
}
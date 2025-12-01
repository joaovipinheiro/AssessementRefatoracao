package br.com.infnet;

public class NotificationService {

    public void notifyUser(String channelType, String message) {
        // 1. Obtém a estratégia correta via Factory (Polimorfismo)
        NotificationChannel channel = NotificationFactory.getChannel(channelType);

        // 2. Executa a ação (O serviço não sabe qual classe concreta está rodando)
        channel.send(message);
    }
}
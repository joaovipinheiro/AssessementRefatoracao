package br.com.infnet;

import java.util.HashMap;
import java.util.Map;

public class NotificationFactory {
    private static final Map<String, NotificationChannel> channels = new HashMap<>();

    // Inicializa o mapa com as instâncias disponíveis (ou referências)
    static {
        channels.put("EMAIL", new EmailChannel());
        channels.put("SMS", new SmsChannel());
        channels.put("PUSH", new PushChannel());
    }

    public static NotificationChannel getChannel(String type) {
        // Retorna a implementação correta ou lança erro se não existir
        if (!channels.containsKey(type)) {
            throw new IllegalArgumentException("Canal de notificação inválido: " + type);
        }
        return channels.get(type);
    }
}
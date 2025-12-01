package br.com.infnet;

public enum InvoiceType {
    SIMPLES(1, "Simples"),
    COM_IMPOSTO(2, "Com imposto"),
    FANTASMA(-1, "Nota fiscal fantasma"),
    DESCONHECIDO(0, "Desconhecido");

    private final int code;
    private final String description;

    InvoiceType(int code, String description) {
        this.code = code;
        this.description = description;
    }

    public String getDescription() {
        return description;
    }

    // Método auxiliar para converter o int legado para Enum
    public static InvoiceType fromCode(int code) {
        for (InvoiceType type : values()) {
            if (type.code == code) return type;
        }
        return DESCONHECIDO;
    }
}
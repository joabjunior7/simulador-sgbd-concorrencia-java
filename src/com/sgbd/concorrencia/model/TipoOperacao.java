package com.sgbd.concorrencia.model;

public enum TipoOperacao {
    READ('R', 1000L),
    WRITE('W', 2000L);

    private final char codigo;
    private final long tempoExecucaoMs;

    TipoOperacao(char codigo, long tempoExecucaoMs) {
        this.codigo = codigo;
        this.tempoExecucaoMs = tempoExecucaoMs;
    }

    public char getCodigo() {
        return codigo;
    }

    public long getTempoExecucaoMs() {
        return tempoExecucaoMs;
    }

    public static TipoOperacao fromChar(char c) {
        if (c == 'W' || c == 'w') return WRITE;
        return READ;
    }
}

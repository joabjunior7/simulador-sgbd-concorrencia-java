package com.sgbd.concorrencia.model;

public class Requisicao {
    private final int id;
    private final int clienteId;
    private final TipoOperacao tipo;
    private final long tabelaDestino;
    private final long timestampChegada;
    private long timestampInicioAtendimento;
    private long timestampFimAtendimento;

    public Requisicao(int clienteId, int id, long tabelaDestino, TipoOperacao tipo) {
        this.clienteId = clienteId;
        this.id = id;
        this.tabelaDestino = tabelaDestino;
        this.tipo = tipo;
        this.timestampChegada = System.currentTimeMillis();
    }

    public int getId() {
        return id;
    }

    public int getClienteId() {
        return clienteId;
    }

    public TipoOperacao getTipo() {
        return tipo;
    }

    public long getTabelaDestino() {
        return tabelaDestino;
    }

    public long getTimestampChegada() {
        return timestampChegada;
    }

    public void registrarInicioAtendimento() {
        this.timestampInicioAtendimento = System.currentTimeMillis();
    }

    public void registrarFimAtendimento() {
        this.timestampFimAtendimento = System.currentTimeMillis();
    }

    public long getTempoEsperaMs() {
        if (timestampInicioAtendimento == 0) return System.currentTimeMillis() - timestampChegada;
        return timestampInicioAtendimento - timestampChegada;
    }

    public long getTempoAtendimentoMs() {
        if (timestampFimAtendimento == 0) return 0;
        return timestampFimAtendimento - timestampInicioAtendimento;
    }

    public long getTempoTotalSistemaMs() {
        if (timestampFimAtendimento == 0) return System.currentTimeMillis() - timestampChegada;
        return timestampFimAtendimento - timestampChegada;
    }

    @Override
    public String toString() {
        return String.format("[C%d:%s%d -> T%d]", clienteId, tipo.getCodigo(), id, tabelaDestino);
    }
}

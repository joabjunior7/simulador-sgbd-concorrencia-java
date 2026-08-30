package com.sgbd.concorrencia.model;

import com.sgbd.concorrencia.engine.Executer;

import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

public class Tabela {
    private final long id;
    private final Queue<Requisicao> filaRequisicoes;
    private boolean travada;
    private final Executer executer;

    public Tabela(long id) {
        this.id = id;
        this.filaRequisicoes = new ConcurrentLinkedQueue<>();
        this.travada = false;
        this.executer = new Executer(this);
        Thread worker = new Thread(this.executer, "Worker-Tabela-" + id);
        worker.setDaemon(true);
        worker.start();
    }

    public long getId() {
        return id;
    }

    public Queue<Requisicao> getFilaRequisicoes() {
        return filaRequisicoes;
    }

    public synchronized boolean isTravada() {
        return travada;
    }

    public synchronized void setTravada(boolean travada) {
        this.travada = travada;
    }

    public void adicionarRequisicao(Requisicao requisicao) {
        filaRequisicoes.add(requisicao);
    }

    public Requisicao proximaRequisicao() {
        return filaRequisicoes.poll();
    }

    public Requisicao espiarRequisicao() {
        return filaRequisicoes.peek();
    }

    public boolean isVazia() {
        return filaRequisicoes.isEmpty();
    }

    public int getTamanhoFila() {
        return filaRequisicoes.size();
    }

    public Executer getExecuter() {
        return executer;
    }
}

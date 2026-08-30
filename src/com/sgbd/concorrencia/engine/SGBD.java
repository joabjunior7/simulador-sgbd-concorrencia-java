package com.sgbd.concorrencia.engine;

import com.sgbd.concorrencia.model.Requisicao;
import com.sgbd.concorrencia.model.Tabela;

import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

public class SGBD implements Runnable {
    private final List<Tabela> tabelas;
    private final Queue<Requisicao> filaChegada;
    private volatile boolean ativo = true;

    public SGBD() {
        this.tabelas = new ArrayList<>();
        this.filaChegada = new ConcurrentLinkedQueue<>();
    }

    public void criarTabelas(int quantidade) {
        for (int i = 1; i <= quantidade; i++) {
            tabelas.add(new Tabela(i));
        }
    }

    public List<Tabela> getTabelas() {
        return tabelas;
    }

    public Queue<Requisicao> getFilaChegada() {
        return filaChegada;
    }

    public void enviarRequisicao(Requisicao requisicao) {
        filaChegada.add(requisicao);
        System.out.printf("[SGBD] Nova requisição recebida: %s | Fila de chegada: %d pendentes%n",
                requisicao, filaChegada.size());
    }

    public void parar() {
        this.ativo = false;
    }

    @Override
    public void run() {
        while (ativo) {
            try {
                Thread.sleep(50);
                Requisicao requisicao = filaChegada.peek();

                if (requisicao != null) {
                    for (Tabela t : tabelas) {
                        if (requisicao.getTabelaDestino() == t.getId()) {
                            t.adicionarRequisicao(requisicao);
                            filaChegada.poll();
                            break;
                        }
                    }
                }
            } catch (InterruptedException e) {
                break;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}

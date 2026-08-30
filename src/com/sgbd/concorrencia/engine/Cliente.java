package com.sgbd.concorrencia.engine;

import com.sgbd.concorrencia.model.Requisicao;
import com.sgbd.concorrencia.model.TipoOperacao;

import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

public class Cliente implements Runnable {
    private final int id;
    private final SGBD sgbd;
    private int contadorRequisicoes = 0;
    private volatile boolean ativo = true;

    public Cliente(SGBD sgbd, int id) {
        this.sgbd = sgbd;
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public void parar() {
        this.ativo = false;
    }

    @Override
    public void run() {
        Random random = new Random();
        while (ativo) {
            try {
                // Intervalo entre requisições geradas por este cliente (1.5 a 3 segundos)
                Thread.sleep(ThreadLocalRandom.current().nextLong(1500, 3000));

                if (sgbd.getTabelas().isEmpty()) continue;

                int totalTabelas = sgbd.getTabelas().size();
                long destino = ThreadLocalRandom.current().nextLong(1, totalTabelas + 1);
                TipoOperacao tipo = random.nextBoolean() ? TipoOperacao.READ : TipoOperacao.WRITE;

                contadorRequisicoes++;
                Requisicao req = new Requisicao(this.id, contadorRequisicoes, destino, tipo);
                sgbd.enviarRequisicao(req);

            } catch (InterruptedException e) {
                break;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}

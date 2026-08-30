package com.sgbd.concorrencia.engine;

import com.sgbd.concorrencia.model.Requisicao;
import com.sgbd.concorrencia.model.Tabela;

public class Executer implements Runnable {
    private final Tabela tabela;
    private volatile boolean ativo = true;

    public Executer(Tabela tabela) {
        this.tabela = tabela;
    }

    public void parar() {
        this.ativo = false;
    }

    @Override
    public void run() {
        while (ativo) {
            try {
                Thread.sleep(100);

                if (!tabela.isTravada() && !tabela.isVazia()) {
                    tabela.setTravada(true);
                    Requisicao req = tabela.proximaRequisicao();

                    if (req != null) {
                        req.registrarInicioAtendimento();
                        System.out.printf("[EXECUTOR T%d] Acessando %s (Espera na fila: %d ms)%n",
                                tabela.getId(), req, req.getTempoEsperaMs());

                        // Simula tempo de processamento conforme tipo (Leitura vs Escrita)
                        Thread.sleep(req.getTipo().getTempoExecucaoMs());

                        req.registrarFimAtendimento();
                        System.out.printf("[EXECUTOR T%d] Concluído: %s | Atendimento: %d ms | Total no sistema: %d ms%n",
                                tabela.getId(), req, req.getTempoAtendimentoMs(), req.getTempoTotalSistemaMs());
                    }

                    tabela.setTravada(false);
                }
            } catch (InterruptedException e) {
                break;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}

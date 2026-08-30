package com.sgbd.concorrencia.view;

import com.sgbd.concorrencia.engine.Cliente;
import com.sgbd.concorrencia.engine.SGBD;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("==========================================================");
        System.out.println("   SIMULADOR DE CONCORRÊNCIA E TRANSAÇÕES EM SGBD (JAVA)  ");
        System.out.println("==========================================================");
        System.out.println("Selecione o modo de execução:");
        System.out.println("1 - Modo Terminal (Logs de Concorrência e Métricas em Tempo Real)");
        System.out.println("2 - Modo Gráfico (Interface Swing)");
        System.out.print("> ");

        Scanner scanner = new Scanner(System.in);
        String opcao = scanner.nextLine().trim();

        if ("2".equals(opcao)) {
            Screen.iniciarInterfaceGrafica();
        } else {
            executarModoConsole();
        }
    }

    public static void executarModoConsole() {
        int totalTabelas = 4;
        int totalClientes = 3;

        System.out.printf("%nIniciando simulação com %d tabelas e %d clientes concorrentes...%n", totalTabelas, totalClientes);
        System.out.println("Pressione Ctrl+C para encerrar a simulação.%n");

        SGBD sgbd = new SGBD();
        sgbd.criarTabelas(totalTabelas);

        Thread threadSGBD = new Thread(sgbd, "Thread-SGBD-Coordenador");
        threadSGBD.start();

        List<Cliente> clientes = new ArrayList<>();
        for (int i = 1; i <= totalClientes; i++) {
            Cliente c = new Cliente(sgbd, i);
            clientes.add(c);
            Thread threadCliente = new Thread(c, "Thread-Cliente-" + i);
            threadCliente.start();
        }
    }
}

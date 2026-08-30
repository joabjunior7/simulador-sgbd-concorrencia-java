package com.sgbd.concorrencia.view;

import com.sgbd.concorrencia.engine.Cliente;
import com.sgbd.concorrencia.engine.SGBD;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class Screen extends JFrame {

    private final SGBD sgbd;
    private final List<Cliente> clientes;
    private final JTextArea logArea;
    private final JButton btnStart;
    private final JSpinner spinnerTabelas;
    private final JSpinner spinnerClientes;
    private boolean rodando = false;

    public Screen() {
        super("Simulador de Concorrência e Transações em SGBD");
        this.sgbd = new SGBD();
        this.clientes = new ArrayList<>();

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(720, 520);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(new EmptyBorder(12, 12, 12, 12));

        // Painel Superior de Configuração
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 10));
        topPanel.setBorder(new TitledBorder("Parâmetros da Simulação"));

        topPanel.add(new JLabel("Tabelas:"));
        spinnerTabelas = new JSpinner(new SpinnerNumberModel(4, 1, 10, 1));
        topPanel.add(spinnerTabelas);

        topPanel.add(new JLabel("Clientes Simultâneos:"));
        spinnerClientes = new JSpinner(new SpinnerNumberModel(3, 1, 10, 1));
        topPanel.add(spinnerClientes);

        btnStart = new JButton("Iniciar Simulação");
        btnStart.addActionListener(e -> alternarSimulacao());
        topPanel.add(btnStart);

        mainPanel.add(topPanel, BorderLayout.NORTH);

        // Área Central de Logs em Tempo Real
        logArea = new JTextArea();
        logArea.setEditable(false);
        logArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        logArea.setBackground(new Color(24, 24, 27));
        logArea.setForeground(new Color(244, 244, 245));
        logArea.setCaretColor(Color.WHITE);

        JScrollPane scrollPane = new JScrollPane(logArea);
        scrollPane.setBorder(new TitledBorder("Logs de Execução, Locks e Filas"));
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        // Rodapé com Legenda
        JPanel footerPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        footerPanel.add(new JLabel("Legenda: [C{id}:{Tipo}{seq} -> T{tabela}] | R = Read (1s) | W = Write (2s)"));
        mainPanel.add(footerPanel, BorderLayout.SOUTH);

        setContentPane(mainPanel);
    }

    private void alternarSimulacao() {
        if (!rodando) {
            rodando = true;
            btnStart.setText("Executando...");
            btnStart.setEnabled(false);
            spinnerTabelas.setEnabled(false);
            spinnerClientes.setEnabled(false);

            int numTabelas = (int) spinnerTabelas.getValue();
            int numClientes = (int) spinnerClientes.getValue();

            logArea.append(String.format("=== Simulação iniciada com %d tabelas e %d clientes ===%n%n",
                    numTabelas, numClientes));

            sgbd.criarTabelas(numTabelas);
            new Thread(sgbd, "Thread-SGBD").start();

            for (int i = 1; i <= numClientes; i++) {
                Cliente c = new Cliente(sgbd, i);
                clientes.add(c);
                new Thread(c, "Thread-Cliente-" + i).start();
            }
        }
    }

    public static void iniciarInterfaceGrafica() {
        SwingUtilities.invokeLater(() -> {
            Screen screen = new Screen();
            screen.setVisible(true);
        });
    }
}

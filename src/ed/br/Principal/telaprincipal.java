package ed.br.Principal;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class telaprincipal {

    public static void main(String[] args) {
        // Cria a janela principal
        JFrame janela = new JFrame("Menu Principal");
        janela.setSize(300, 250);
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        janela.setLayout(null); 

        // Botão 1: Agenda de Contatos
        JButton btnContatos = new JButton("Agenda de Contatos");
        btnContatos.setBounds(50, 30, 180, 30);
        
        // Ação do botão de contatos
        btnContatos.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(janela, "Abrindo a Agenda de Contatos...");
              
            }
        });

        // Botão 2: Agenda de Anotações
        JButton btnAnotacoes = new JButton("Agenda de Anotações");
        btnAnotacoes.setBounds(50, 80, 180, 30);
        
        // Ação do botão de anotações
        btnAnotacoes.addActionListener(new ActionListener() {
            public void nomenclature(ActionEvent e) {} 
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(janela, "Abrindo a Agenda de Anotações...");
              
            }
        });

        // Botão 3: Sair
        JButton btnSair = new JButton("Sair");
        btnSair.setBounds(50, 130, 180, 30);
        
        // Ação do botão sair
        btnSair.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0); // Fecha o programa
            }
        });

        // Adiciona os botões na janela
        janela.add(btnContatos);
        janela.add(btnAnotacoes);
        janela.add(btnSair);

        // Deixa a janela visível
        janela.setLocationRelativeTo(null); // Centraliza na tela
        janela.setVisible(true);
    }
}
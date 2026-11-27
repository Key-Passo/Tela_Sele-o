package ed.br.Principal;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TelaPrincipal extends JFrame {

    private static final long serialVersionUID = 1L;

    public TelaPrincipal() {
        setTitle("KeyPasso - Menu Principal");
        setSize(850, 520);
        setMinimumSize(new Dimension(800, 480));
        setResizable(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Fundo com a cor escura exata do seu projeto
        JPanel panelBackground = new JPanel();
        panelBackground.setBackground(new Color(13, 17, 23));
        panelBackground.setLayout(null); // Posicionamento manual
        add(panelBackground);

        // Cor de Azul padrão para todos os botões (combinando com o tema)
        Color AZUL_BOTAO = new Color(0, 120, 215);

        // --- BOTÕES DE SELEÇÃO ---

        // Botão 1: Agenda de Contatos
        JButton btnContatos = new JButton("Agenda de Contatos");
        btnContatos.setBounds(500, 130, 220, 42);
        btnContatos.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnContatos.setBackground(AZUL_BOTAO);
        btnContatos.setForeground(Color.WHITE);
        btnContatos.setFocusPainted(false);
        btnContatos.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(null, "Abrindo a Agenda de Contatos...");
            }
        });

        // Botão 2: Agenda de Anotações
        JButton btnAnotacoes = new JButton("Agenda de Anotações");
        btnAnotacoes.setBounds(500, 190, 220, 42);
        btnAnotacoes.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnAnotacoes.setBackground(AZUL_BOTAO);
        btnAnotacoes.setForeground(Color.WHITE);
        btnAnotacoes.setFocusPainted(false);
        btnAnotacoes.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(null, "Abrindo a Agenda de Anotações...");
            }
        });

        // Botão 3: Sair (Menor e alinhado à direita, mas com a mesma cor)
        JButton btnSair = new JButton("Sair");
        btnSair.setBounds(600, 250, 120, 38);
        btnSair.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnSair.setBackground(AZUL_BOTAO);
        btnSair.setForeground(Color.WHITE);
        btnSair.setFocusPainted(false);
        btnSair.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });

        // Adiciona os botões no painel
        panelBackground.add(btnContatos);
        panelBackground.add(btnAnotacoes);
        panelBackground.add(btnSair);
    }

    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> {
            new TelaPrincipal().setVisible(true);
        });
    }
}
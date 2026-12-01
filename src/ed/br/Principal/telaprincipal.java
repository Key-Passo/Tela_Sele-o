package ed.br.Principal;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RadialGradientPaint;
import java.awt.RenderingHints;
import java.awt.Point;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.geom.RoundRectangle2D;

public class TelaPrincipal extends JFrame {

    private static final long serialVersionUID = 1L;

    private final Color AZUL_NEON = new Color(0, 136, 255);
    private final Color BG_BOTAO = new Color(20, 32, 52);
    private final Color BG_BOTAO_HOVER = new Color(30, 48, 75);
    private final Color BRANCO = new Color(255, 255, 255);
    private final Color CINZA_TEXTO = new Color(150, 165, 190);

    public TelaPrincipal() {
        setTitle("KeyPasso - Tela de Seleção");
        setSize(850, 520);
        setMinimumSize(new Dimension(800, 480));
        setResizable(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);


        JPanel panelBackground = new JPanel() {
            private static final long serialVersionUID = 1L;
           
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                java.awt.GradientPaint gp = new java.awt.GradientPaint(
                    0, 0, new Color(18, 28, 48),
                    getWidth(), getHeight(), new Color(6, 10, 18)
                );
                g2.setPaint(gp);
                g2.fillRect(0, 0, getWidth(), getHeight());
                
                RadialGradientPaint rgb = new RadialGradientPaint(
                    new Point(getWidth() / 4, getHeight() / 2),
                    500f,
                    new float[]{0.0f, 1.0f},
                    new Color[]{new Color(0, 110, 220, 35), new Color(0, 0, 0, 120)}
                );
                g2.setPaint(rgb);
                g2.fillRect(0, 0, getWidth(), getHeight());

               
                int xLinha = getWidth() / 2;
                g2.setColor(new Color(255, 255, 255, 30));
                g2.setStroke(new java.awt.BasicStroke(1f));
                g2.drawLine(xLinha, 50, xLinha, getHeight() - 50);

                g2.dispose();
            }
        };
        panelBackground.setLayout(null);
        add(panelBackground);

        
        JPanel panelCabecalho = new JPanel() {
            private static final long serialVersionUID = 1L;
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                g2.setColor(AZUL_NEON);
                g2.fillRoundRect(0, 4, 4, getHeight() - 8, 4, 4);

                g2.dispose();
            }
        };
        panelCabecalho.setBounds(460, 90, 320, 50);
        panelCabecalho.setBackground(new Color(0, 0, 0, 0));
        panelCabecalho.setLayout(null);

        JLabel lblMenu = new JLabel("MENU DE OPÇÕES");
        lblMenu.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblMenu.setForeground(BRANCO);
        lblMenu.setBounds(14, 0, 300, 22);

        JLabel lblSub = new JLabel("Escolha uma opção para continuar:");
        lblSub.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblSub.setForeground(CINZA_TEXTO);
        lblSub.setBounds(14, 26, 300, 18);

        panelCabecalho.add(lblMenu);
        panelCabecalho.add(lblSub);
        panelBackground.add(panelCabecalho);

        JButton btnContatos = criarBotaoEstilizado("Agenda de Contatos");
        btnContatos.setBounds(460, 170, 310, 42);
        btnContatos.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(null, "Abrindo a Agenda de Contatos...");
            }
        });

        JButton btnAnotacoes = criarBotaoEstilizado("Agenda de Anotações");
        btnAnotacoes.setBounds(460, 228, 310, 42);
        btnAnotacoes.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(null, "Abrindo a Agenda de Anotações...");
            }
        });

        JButton btnSair = criarBotaoEstilizado("Voltar");
        btnSair.setBounds(535, 286, 160, 38);
        btnSair.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });

        panelBackground.add(btnContatos);
        panelBackground.add(btnAnotacoes);
        panelBackground.add(btnSair);
    }

    private JButton criarBotaoEstilizado(String texto) {
        JButton btn = new JButton(texto) {
            private static final long serialVersionUID = 1L;
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                int w = getWidth();
                int h = getHeight();
                boolean hover = getModel().isRollover();

                g2.setColor(hover ? BG_BOTAO_HOVER : BG_BOTAO);
                g2.fill(new RoundRectangle2D.Float(0, 0, w, h, 10, 10));

                g2.setColor(new Color(0, 136, 255, 90));
                g2.setStroke(new java.awt.BasicStroke(1.2f));
                g2.draw(new RoundRectangle2D.Float(0, 0, w - 1, h - 1, 10, 10));

                g2.setFont(getFont());
                java.awt.FontMetrics fm = g2.getFontMetrics();
                int xText = (w - fm.stringWidth(getText())) / 2;
                int yText = (h + fm.getAscent() - fm.getDescent()) / 2;

                g2.setColor(BRANCO);
                g2.drawString(getText(), xText, yText);

                g2.dispose();
            }
        };

        btn.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        btn.setContentAreaFilled(false);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        return btn;
    }

    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> {
            new TelaPrincipal().setVisible(true);
        });
    }
}

package br.com.rotavia.view;

import javax.swing.*;
import java.awt.*;

public final class Estilo {

    public static final Color TURQUESA = new Color(20, 124, 131);
    public static final Color AGUA = new Color(107, 190, 173);
    public static final Color FUNDO = new Color(232, 242, 240);

    private Estilo() {}

    public static void configurar(JFrame f, String titulo) {
        f.setTitle(titulo + " | RotaVia");
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.getContentPane().setBackground(FUNDO);
    }

    public static JButton botao(String texto) {
        JButton b = new JButton(texto);
        b.setBackground(TURQUESA);
        b.setForeground(Color.WHITE);
        b.setFocusPainted(false);
        b.setFont(new Font("Arial", Font.BOLD, 14));
        return b;
    }

    // Cria um painel com layout padrão
    public static JPanel painel() {
        JPanel p = new JPanel();
        p.setBackground(FUNDO);
        return p;
    }

    // Cria um painel recebendo um layout personalizado
    public static JPanel painel(LayoutManager layout) {
        JPanel p = new JPanel(layout);
        p.setBackground(FUNDO);
        return p;
    }

    public static JLabel titulo(String t) {
        JLabel l = new JLabel(t);
        l.setFont(new Font("Arial", Font.BOLD, 24));
        l.setForeground(new Color(36, 91, 85));
        return l;
    }
}

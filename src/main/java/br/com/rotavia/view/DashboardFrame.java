package br.com.rotavia.view;

import br.com.rotavia.model.Usuario;
import javax.swing.*;
import java.awt.*;

public class DashboardFrame extends JFrame {
    public DashboardFrame(Usuario usuario){
        Estilo.configurar(this,"Início");setSize(650,430);setLocationRelativeTo(null);
        JPanel p=Estilo.painel(new BorderLayout(12,12));p.setBorder(BorderFactory.createEmptyBorder(25,30,25,30));
        JLabel boasVindas=Estilo.titulo("Olá, "+usuario.getNome()+"!");p.add(boasVindas,BorderLayout.NORTH);
        JPanel menu=Estilo.painel(new GridLayout(3,2,12,12));
        JButton criar=Estilo.botao("Criar roteiro"),ver=Estilo.botao("Meus roteiros"),
        perfil=Estilo.botao("Meu perfil"),premium=Estilo.botao("Premium"),sair=Estilo.botao("Sair");
        menu.add(criar);menu.add(ver);menu.add(perfil);menu.add(premium);menu.add(sair);
        p.add(menu,BorderLayout.CENTER);add(p);
        criar.addActionListener(e->new RoteirosFrame(usuario).setVisible(true));
        ver.addActionListener(e->new ListaRoteirosFrame(usuario).setVisible(true));
        perfil.addActionListener(e->new PerfilFrame(usuario).setVisible(true));
        premium.addActionListener(e->JOptionPane.showMessageDialog(this,"RotaVia Premium\nÁrea demonstrativa: benefícios e recursos premium."));
        sair.addActionListener(e->{new LoginFrame().setVisible(true);dispose();});
    }
}

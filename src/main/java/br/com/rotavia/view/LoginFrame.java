package br.com.rotavia.view;

import br.com.rotavia.dao.UsuarioDAO;
import br.com.rotavia.model.Usuario;
import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {
    private final JTextField email=new JTextField(22);
    private final JPasswordField senha=new JPasswordField(22);
    public LoginFrame(){
        Estilo.configurar(this,"Entrar");setSize(430,330);setLocationRelativeTo(null);
        JPanel p=Estilo.painel();p.setLayout(new GridBagLayout());GridBagConstraints g=new GridBagConstraints();
        g.insets=new Insets(8,8,8,8);g.gridx=0;g.gridy=0;g.gridwidth=2;p.add(Estilo.titulo("RotaVia"),g);
        g.gridwidth=1;g.gridy++;g.anchor=GridBagConstraints.LINE_END;p.add(new JLabel("E-mail:"),g);
        g.gridx=1;g.anchor=GridBagConstraints.LINE_START;p.add(email,g);
        g.gridx=0;g.gridy++;g.anchor=GridBagConstraints.LINE_END;p.add(new JLabel("Senha:"),g);
        g.gridx=1;g.anchor=GridBagConstraints.LINE_START;p.add(senha,g);
        JButton entrar=Estilo.botao("Entrar"), cadastro=Estilo.botao("Criar conta");
        g.gridx=0;g.gridy++;g.anchor=GridBagConstraints.CENTER;p.add(entrar,g);g.gridx=1;p.add(cadastro,g);
        entrar.addActionListener(e->login());cadastro.addActionListener(e->new CadastroFrame().setVisible(true));
        add(p);
    }
    private void login(){
        try{
            Usuario u=new UsuarioDAO().autenticar(email.getText().trim(),senha.getPassword());
            if(u==null){JOptionPane.showMessageDialog(this,"E-mail ou senha inválidos.");return;}
            new DashboardFrame(u).setVisible(true);dispose();
        }catch(Exception ex){JOptionPane.showMessageDialog(this,"Falha ao acessar o banco: "+ex.getMessage(),"Erro",JOptionPane.ERROR_MESSAGE);}
    }
}

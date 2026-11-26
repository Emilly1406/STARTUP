package br.com.rotavia.view;

import br.com.rotavia.dao.UsuarioDAO;
import br.com.rotavia.model.Usuario;
import br.com.rotavia.util.SenhaUtil;
import javax.swing.*;
import java.awt.*;

public class CadastroFrame extends JFrame {
    private final JTextField nome=new JTextField(20),email=new JTextField(20),telefone=new JTextField(20),
      cidade=new JTextField(20),pais=new JTextField(20),idade=new JTextField(5);
    private final JPasswordField senha=new JPasswordField(20);
    public CadastroFrame(){
        Estilo.configurar(this,"Cadastro");setSize(470,490);setLocationRelativeTo(null);
        JPanel p=Estilo.painel(new GridLayout(0,2,8,8));
        p.setBorder(BorderFactory.createEmptyBorder(18,22,18,22));
        p.add(Estilo.titulo("Criar conta"));p.add(new JLabel(""));
        campo(p,"Nome",nome);campo(p,"E-mail",email);campo(p,"Senha",senha);campo(p,"Telefone",telefone);
        campo(p,"Cidade",cidade);campo(p,"País",pais);campo(p,"Idade",idade);
        JButton salvar=Estilo.botao("Cadastrar");p.add(new JLabel(""));p.add(salvar);add(p);
        salvar.addActionListener(e->salvar());
    }
    private void campo(JPanel p,String l,JComponent c){p.add(new JLabel(l+":"));p.add(c);}
    private void salvar(){
        try{
            if(nome.getText().isBlank()||email.getText().isBlank()||senha.getPassword().length==0)throw new IllegalArgumentException("Preencha nome, e-mail e senha.");
            Usuario u=new Usuario();u.setNome(nome.getText().trim());u.setEmail(email.getText().trim());
            u.setSenha(SenhaUtil.gerarHash(senha.getPassword()));u.setTelefone(telefone.getText());
            u.setCidade(cidade.getText());u.setPais(pais.getText());
            u.setIdade(idade.getText().isBlank()?null:Integer.valueOf(idade.getText()));
            new UsuarioDAO().cadastrar(u);JOptionPane.showMessageDialog(this,"Conta criada! Agora faça login.");dispose();
        }catch(Exception ex){JOptionPane.showMessageDialog(this,"Não foi possível cadastrar: "+ex.getMessage());}
    }
}

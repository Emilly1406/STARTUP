package br.com.rotavia.view;

import br.com.rotavia.dao.UsuarioDAO;
import br.com.rotavia.model.Usuario;
import javax.swing.*;
import java.awt.*;

public class PerfilFrame extends JFrame {
    private final Usuario usuario;
    private final JTextField nome=new JTextField(20),email=new JTextField(20),telefone=new JTextField(20),
      cidade=new JTextField(20),pais=new JTextField(20),idade=new JTextField(5);
    public PerfilFrame(Usuario u){
        usuario=u;Estilo.configurar(this,"Perfil");setSize(470,430);setLocationRelativeTo(null);
        nome.setText(u.getNome());email.setText(u.getEmail());telefone.setText(u.getTelefone());
        cidade.setText(u.getCidade());pais.setText(u.getPais());idade.setText(u.getIdade()==null?"":u.getIdade().toString());
        JPanel p=Estilo.painel(new GridLayout(0,2,8,8));p.setBorder(BorderFactory.createEmptyBorder(20,25,20,25));
        p.add(Estilo.titulo("Meu perfil"));p.add(new JLabel(""));
        campo(p,"Nome",nome);campo(p,"E-mail",email);campo(p,"Telefone",telefone);campo(p,"Cidade",cidade);campo(p,"País",pais);campo(p,"Idade",idade);
        JButton salvar=Estilo.botao("Salvar alterações");p.add(new JLabel(""));p.add(salvar);add(p);
        salvar.addActionListener(e->salvar());
    }
    private void campo(JPanel p,String l,JComponent c){p.add(new JLabel(l+":"));p.add(c);}
    private void salvar(){
        try{
            if(nome.getText().isBlank()||email.getText().isBlank())throw new IllegalArgumentException("Nome e e-mail são obrigatórios.");
            usuario.setNome(nome.getText().trim());usuario.setEmail(email.getText().trim());usuario.setTelefone(telefone.getText());
            usuario.setCidade(cidade.getText());usuario.setPais(pais.getText());
            usuario.setIdade(idade.getText().isBlank()?null:Integer.valueOf(idade.getText()));
            new UsuarioDAO().atualizar(usuario);JOptionPane.showMessageDialog(this,"Perfil atualizado!");dispose();
        }catch(Exception e){JOptionPane.showMessageDialog(this,"Erro ao atualizar: "+e.getMessage());}
    }
}

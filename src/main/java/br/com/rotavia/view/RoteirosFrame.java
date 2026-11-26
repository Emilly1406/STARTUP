package br.com.rotavia.view;

import br.com.rotavia.dao.RoteiroDAO;
import br.com.rotavia.model.*;
import javax.swing.*;
import java.awt.*;
import java.math.BigDecimal;

public class RoteirosFrame extends JFrame {
    private final Usuario usuario;
    private final JTextField destino=new JTextField(22),dias=new JTextField("3",8),orcamento=new JTextField("0.00",10),estilo=new JTextField(18);
    private final JTextArea obs=new JTextArea(5,24);
    public RoteirosFrame(Usuario u){
        usuario=u;Estilo.configurar(this,"Criar roteiro");setSize(500,470);setLocationRelativeTo(null);
        JPanel p=Estilo.painel(new GridBagLayout());GridBagConstraints g=new GridBagConstraints();g.insets=new Insets(7,7,7,7);g.fill=GridBagConstraints.HORIZONTAL;
        g.gridx=0;g.gridy=0;g.gridwidth=2;p.add(Estilo.titulo("Planeje sua viagem"),g);g.gridwidth=1;
        campo(p,g,1,"Destino",destino);campo(p,g,2,"Quantidade de dias",dias);campo(p,g,3,"Orçamento (R$)",orcamento);campo(p,g,4,"Estilo da viagem",estilo);
        g.gridx=0;g.gridy=5;p.add(new JLabel("Observações:"),g);g.gridx=1;p.add(new JScrollPane(obs),g);
        JButton salvar=Estilo.botao("Salvar roteiro");g.gridx=1;g.gridy=6;p.add(salvar,g);add(p);
        salvar.addActionListener(e->salvar());
    }
    private void campo(JPanel p,GridBagConstraints g,int y,String label,JComponent c){g.gridx=0;g.gridy=y;p.add(new JLabel(label+":"),g);g.gridx=1;p.add(c,g);}
    private void salvar(){
        try{
            if(destino.getText().isBlank())throw new IllegalArgumentException("Informe o destino.");
            int n=Integer.parseInt(dias.getText());if(n<1)throw new IllegalArgumentException("Os dias devem ser maior que zero.");
            BigDecimal valor=new BigDecimal(orcamento.getText().replace(",","."));
            if(valor.signum()<0)throw new IllegalArgumentException("Orçamento não pode ser negativo.");
            Roteiro r=new Roteiro();r.setUsuarioId(usuario.getId());r.setDestino(destino.getText().trim());r.setDias(n);
            r.setOrcamento(valor);r.setEstilo(estilo.getText());r.setObservacoes(obs.getText());
            new RoteiroDAO().inserir(r);
            String sugestao="ROTEIRO - "+r.getDestino()+"\nDuração: "+n+" dias\nOrçamento: R$ "+valor+
              "\nEstilo: "+r.getEstilo()+"\n\nSugestão de organização:\n"+gerarSugestao(n);
            JTextArea area=new JTextArea(sugestao,16,35);area.setEditable(false);
            JOptionPane.showMessageDialog(this,new JScrollPane(area),"Roteiro salvo",JOptionPane.INFORMATION_MESSAGE);dispose();
        }catch(Exception ex){JOptionPane.showMessageDialog(this,"Confira os dados: "+ex.getMessage());}
    }
    private String gerarSugestao(int n){
        StringBuilder s=new StringBuilder();
        for(int i=1;i<=n;i++)s.append("Dia ").append(i).append(": manhã para pontos turísticos, tarde para experiências locais e noite para gastronomia.\n");
        s.append("\nPesquise hospedagem, transporte e horários antes da viagem. Sugestões genéricas: confirme informações atualizadas no destino.");
        return s.toString();
    }
}

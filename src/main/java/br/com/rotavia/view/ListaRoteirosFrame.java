package br.com.rotavia.view;

import br.com.rotavia.dao.RoteiroDAO;
import br.com.rotavia.model.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ListaRoteirosFrame extends JFrame {
    private final Usuario usuario;
    private final DefaultTableModel modelo=new DefaultTableModel(new Object[]{"ID","Destino","Dias","Orçamento","Estilo","Observações"},0){
        public boolean isCellEditable(int r,int c){return false;}
    };
    private final JTable tabela=new JTable(modelo);
    public ListaRoteirosFrame(Usuario u){
        usuario=u;Estilo.configurar(this,"Meus roteiros");setSize(780,420);setLocationRelativeTo(null);
        JPanel p=Estilo.painel(new BorderLayout(8,8));p.setBorder(BorderFactory.createEmptyBorder(15,15,15,15));
        p.add(Estilo.titulo("Meus roteiros e histórico"),BorderLayout.NORTH);p.add(new JScrollPane(tabela),BorderLayout.CENTER);
        JPanel a=Estilo.painel();JButton atualizar=Estilo.botao("Atualizar"),editar=Estilo.botao("Editar"),excluir=Estilo.botao("Excluir");
        a.add(atualizar);a.add(editar);a.add(excluir);p.add(a,BorderLayout.SOUTH);add(p);
        atualizar.addActionListener(e->carregar());editar.addActionListener(e->editar());excluir.addActionListener(e->excluir());carregar();
    }
    private void carregar(){
        try{modelo.setRowCount(0);List<Roteiro> lista=new RoteiroDAO().listar(usuario.getId());
            for(Roteiro r:lista)modelo.addRow(new Object[]{r.getId(),r.getDestino(),r.getDias(),r.getOrcamento(),r.getEstilo(),r.getObservacoes()});
        }catch(Exception e){JOptionPane.showMessageDialog(this,"Erro ao listar: "+e.getMessage());}
    }
    private int selecionado(){int row=tabela.getSelectedRow();if(row<0){JOptionPane.showMessageDialog(this,"Selecione um roteiro.");return -1;}return (int)modelo.getValueAt(row,0);}
    private void editar(){
        int row=tabela.getSelectedRow();if(selecionado()<0)return;
        try{
            Roteiro r=new Roteiro();r.setId((int)modelo.getValueAt(row,0));r.setUsuarioId(usuario.getId());
            String destino=JOptionPane.showInputDialog(this,"Destino:",modelo.getValueAt(row,1));if(destino==null)return;
            String dias=JOptionPane.showInputDialog(this,"Dias:",modelo.getValueAt(row,2));if(dias==null)return;
            String orc=JOptionPane.showInputDialog(this,"Orçamento:",modelo.getValueAt(row,3));if(orc==null)return;
            String estilo=JOptionPane.showInputDialog(this,"Estilo:",modelo.getValueAt(row,4));if(estilo==null)return;
            String obs=JOptionPane.showInputDialog(this,"Observações:",modelo.getValueAt(row,5));if(obs==null)return;
            r.setDestino(destino);r.setDias(Integer.parseInt(dias));r.setOrcamento(new java.math.BigDecimal(orc.replace(",",".")));
            r.setEstilo(estilo);r.setObservacoes(obs);new RoteiroDAO().atualizar(r);carregar();
        }catch(Exception e){JOptionPane.showMessageDialog(this,"Não foi possível editar: "+e.getMessage());}
    }
    private void excluir(){
        int id=selecionado();if(id<0)return;
        if(JOptionPane.showConfirmDialog(this,"Excluir este roteiro?","Confirmar",JOptionPane.YES_NO_OPTION)==JOptionPane.YES_OPTION){
            try{new RoteiroDAO().excluir(id,usuario.getId());carregar();}catch(Exception e){JOptionPane.showMessageDialog(this,"Erro: "+e.getMessage());}
        }
    }
}

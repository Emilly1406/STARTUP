package br.com.rotavia.dao;

import br.com.rotavia.config.BancoDados;
import br.com.rotavia.model.Roteiro;
import java.sql.*;
import java.util.*;

public class RoteiroDAO {
    public void inserir(Roteiro r)throws SQLException{
        String sql="INSERT INTO roteiros(usuario_id,destino,dias,orcamento,estilo,observacoes) VALUES(?,?,?,?,?,?)";
        try(Connection c=BancoDados.conectar();PreparedStatement p=c.prepareStatement(sql)){
            preencher(p,r); p.executeUpdate();
        }
    }
    public List<Roteiro> listar(int usuarioId)throws SQLException{
        List<Roteiro> lista=new ArrayList<>();
        try(Connection c=BancoDados.conectar();PreparedStatement p=c.prepareStatement("SELECT * FROM roteiros WHERE usuario_id=? ORDER BY criado_em DESC")){
            p.setInt(1,usuarioId);
            try(ResultSet rs=p.executeQuery()){while(rs.next())lista.add(mapear(rs));}
        } return lista;
    }
    public void atualizar(Roteiro r)throws SQLException{
        String sql="UPDATE roteiros SET destino=?,dias=?,orcamento=?,estilo=?,observacoes=? WHERE id=? AND usuario_id=?";
        try(Connection c=BancoDados.conectar();PreparedStatement p=c.prepareStatement(sql)){
            p.setString(1,r.getDestino());p.setInt(2,r.getDias());p.setBigDecimal(3,r.getOrcamento());
            p.setString(4,r.getEstilo());p.setString(5,r.getObservacoes());p.setInt(6,r.getId());p.setInt(7,r.getUsuarioId());p.executeUpdate();
        }
    }
    public void excluir(int id,int usuarioId)throws SQLException{
        try(Connection c=BancoDados.conectar();PreparedStatement p=c.prepareStatement("DELETE FROM roteiros WHERE id=? AND usuario_id=?")){
            p.setInt(1,id);p.setInt(2,usuarioId);p.executeUpdate();
        }
    }
    private void preencher(PreparedStatement p,Roteiro r)throws SQLException{
        p.setInt(1,r.getUsuarioId());p.setString(2,r.getDestino());p.setInt(3,r.getDias());
        p.setBigDecimal(4,r.getOrcamento());p.setString(5,r.getEstilo());p.setString(6,r.getObservacoes());
    }
    private Roteiro mapear(ResultSet rs)throws SQLException{
        Roteiro r=new Roteiro();r.setId(rs.getInt("id"));r.setUsuarioId(rs.getInt("usuario_id"));
        r.setDestino(rs.getString("destino"));r.setDias(rs.getInt("dias"));r.setOrcamento(rs.getBigDecimal("orcamento"));
        r.setEstilo(rs.getString("estilo"));r.setObservacoes(rs.getString("observacoes"));return r;
    }
}

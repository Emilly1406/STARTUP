package br.com.rotavia.dao;

import br.com.rotavia.config.BancoDados;
import br.com.rotavia.model.Usuario;
import java.sql.*;

public class UsuarioDAO {
    public Usuario autenticar(String email, char[] senha) throws SQLException {
        String sql="SELECT * FROM usuarios WHERE email=?";
        try(Connection c=BancoDados.conectar(); PreparedStatement p=c.prepareStatement(sql)){
            p.setString(1,email);
            try(ResultSet r=p.executeQuery()){
                if(r.next() && br.com.rotavia.util.SenhaUtil.verificar(senha,r.getString("senha"))){
                    return mapear(r);
                }
            }
        }
        return null;
    }
    public boolean cadastrar(Usuario u) throws SQLException {
        String sql="INSERT INTO usuarios(nome,senha,email,telefone,cidade,pais,idade) VALUES(?,?,?,?,?,?,?)";
        try(Connection c=BancoDados.conectar(); PreparedStatement p=c.prepareStatement(sql)){
            p.setString(1,u.getNome()); p.setString(2,u.getSenha()); p.setString(3,u.getEmail());
            p.setString(4,u.getTelefone()); p.setString(5,u.getCidade()); p.setString(6,u.getPais());
            if(u.getIdade()==null) p.setNull(7,Types.INTEGER); else p.setInt(7,u.getIdade());
            return p.executeUpdate()==1;
        }
    }
    public boolean atualizar(Usuario u) throws SQLException {
        String sql="UPDATE usuarios SET nome=?,email=?,telefone=?,cidade=?,pais=?,idade=? WHERE id=?";
        try(Connection c=BancoDados.conectar(); PreparedStatement p=c.prepareStatement(sql)){
            p.setString(1,u.getNome()); p.setString(2,u.getEmail()); p.setString(3,u.getTelefone());
            p.setString(4,u.getCidade()); p.setString(5,u.getPais());
            if(u.getIdade()==null) p.setNull(6,Types.INTEGER); else p.setInt(6,u.getIdade());
            p.setInt(7,u.getId()); return p.executeUpdate()==1;
        }
    }
    private Usuario mapear(ResultSet r)throws SQLException{
        Usuario u=new Usuario(); u.setId(r.getInt("id")); u.setNome(r.getString("nome"));
        u.setEmail(r.getString("email")); u.setTelefone(r.getString("telefone"));
        u.setCidade(r.getString("cidade")); u.setPais(r.getString("pais"));
        int idade=r.getInt("idade"); u.setIdade(r.wasNull()?null:idade); return u;
    }
}

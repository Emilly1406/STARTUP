package br.com.rotavia.model;

public class Usuario {
    private int id;
    private String nome, senha, email, telefone, cidade, pais;
    private Integer idade;

    public Usuario() {}
    public Usuario(int id, String nome, String senha, String email, String telefone, String cidade, String pais, Integer idade) {
        this.id=id; this.nome=nome; this.senha=senha; this.email=email; this.telefone=telefone;
        this.cidade=cidade; this.pais=pais; this.idade=idade;
    }
    public int getId(){return id;} public void setId(int v){id=v;}
    public String getNome(){return nome;} public void setNome(String v){nome=v;}
    public String getSenha(){return senha;} public void setSenha(String v){senha=v;}
    public String getEmail(){return email;} public void setEmail(String v){email=v;}
    public String getTelefone(){return telefone;} public void setTelefone(String v){telefone=v;}
    public String getCidade(){return cidade;} public void setCidade(String v){cidade=v;}
    public String getPais(){return pais;} public void setPais(String v){pais=v;}
    public Integer getIdade(){return idade;} public void setIdade(Integer v){idade=v;}
}

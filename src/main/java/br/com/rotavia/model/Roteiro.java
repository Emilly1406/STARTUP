package br.com.rotavia.model;

import java.math.BigDecimal;

public class Roteiro {
    private int id, usuarioId, dias;
    private String destino, estilo, observacoes;
    private BigDecimal orcamento;
    public int getId(){return id;} public void setId(int v){id=v;}
    public int getUsuarioId(){return usuarioId;} public void setUsuarioId(int v){usuarioId=v;}
    public int getDias(){return dias;} public void setDias(int v){dias=v;}
    public String getDestino(){return destino;} public void setDestino(String v){destino=v;}
    public String getEstilo(){return estilo;} public void setEstilo(String v){estilo=v;}
    public String getObservacoes(){return observacoes;} public void setObservacoes(String v){observacoes=v;}
    public BigDecimal getOrcamento(){return orcamento;} public void setOrcamento(BigDecimal v){orcamento=v;}
}

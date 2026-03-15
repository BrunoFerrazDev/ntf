
package com.nfce.model;

import jakarta.persistence.*;

@Entity
public class NotaFiscal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String cliente;
    private String produto;
    private Double valor;

    public Long getId() { return id; }

    public String getCliente() { return cliente; }
    public void setCliente(String cliente) { this.cliente = cliente; }

    public String getProduto() { return produto; }
    public void setProduto(String produto) { this.produto = produto; }

    public Double getValor() { return valor; }
    public void setValor(Double valor) { this.valor = valor; }
}

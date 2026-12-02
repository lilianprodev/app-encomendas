package com.financialcontrol.encomendas.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Encomenda {

    private Long id;
    private Cliente cliente;
    private LocalDate dataEntrega;
    private FormaPagamento formaPagamento;
    private StatusEncomenda status;
    private List<ItemEncomenda> itens = new ArrayList<>();

    public Encomenda(Cliente cliente, LocalDate dataEntrega,
                     FormaPagamento formaPagamento) {
        this.cliente = cliente;
        this.dataEntrega = dataEntrega;
        this.formaPagamento = formaPagamento;
        this.status = StatusEncomenda.PENDENTE;
    }

    public void adicionarItem(ItemEncomenda item) {
        itens.add(item);
    }

    public BigDecimal getTotal() {
        BigDecimal total = BigDecimal.ZERO;
        for (ItemEncomenda item : itens) {
            total = total.add(item.getSubtotal());
        }
        return total;
    }

    public BigDecimal getLucro() {
        BigDecimal lucro = BigDecimal.ZERO;
        for (ItemEncomenda item : itens) {
            lucro = lucro.add(item.getLucro());
        }
        return lucro;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public LocalDate getDataEntrega() {
        return dataEntrega;
    }

    public void setDataEntrega(LocalDate dataEntrega) {
        this.dataEntrega = dataEntrega;
    }

    public FormaPagamento getFormaPagamento() {
        return formaPagamento;
    }

    public void setFormaPagamento(FormaPagamento formaPagamento) {
        this.formaPagamento = formaPagamento;
    }

    public StatusEncomenda getStatus() {
        return status;
    }

    public void setStatus(StatusEncomenda status) {
        this.status = status;
    }

    public List<ItemEncomenda> getItens() {
        return itens;
    }

    public void setItens(List<ItemEncomenda> itens) {
        this.itens = itens;
    }
    
}
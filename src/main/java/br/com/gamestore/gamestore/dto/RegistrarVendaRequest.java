package br.com.gamestore.gamestore.dto;

import java.util.List;

public class RegistrarVendaRequest {

    private Long clienteId;
    private String formaPagamento;
    private List<ItemVendaRequest> itens;
    
    public Long getClienteId(){
        return clienteId;
    }

    public void setClienteId(Long clienteId) {
    this.clienteId = clienteId;
    }

    public String  getFormaPagamento(){
        return formaPagamento;
    }

    public void setFormaPagamento(String formaPAgamento){
        this.formaPagamento = formaPAgamento;
    }

    public List<ItemVendaRequest> getItens(){
        return itens;
    }

    public void setItens(List<ItemVendaRequest> itens){
        this.itens = itens;
    }
    
}


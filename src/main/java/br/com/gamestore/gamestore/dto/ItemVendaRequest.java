package br.com.gamestore.gamestore.dto;

public class ItemVendaRequest {

    private Long jogoId;
    private Integer quantidade;

    public Long getJogoId(){
        return jogoId;
    }

    public void setJogoId(Long jogoId){
        this.jogoId = jogoId;
    }

    public Integer getQuantidade(){
        return quantidade;
    }

    public void setQuantidade(Integer quantidade){
        this.quantidade = quantidade;
    }

}

package br.com.gamestore.gamestore.service;

import java.math.BigDecimal;
import java.util.List;


import org.springframework.stereotype.Service;

import br.com.gamestore.gamestore.ClienteRepository;
import br.com.gamestore.gamestore.ItemVenda;
import br.com.gamestore.gamestore.Cliente;
import br.com.gamestore.gamestore.Jogo;
import br.com.gamestore.gamestore.JogoRepository;
import br.com.gamestore.gamestore.VendaRepository;
import br.com.gamestore.gamestore.ItemVenda;

@Service
public class VendaService {

    private final VendaRepository vendaRepository;
    private final ClienteRepository clienteRepository;
    private final JogoRepository jogoRepository;

    public VendaService(
            VendaRepository vendaRepository,
            ClienteRepository clienteRepository,
            JogoRepository jogoRepository) {

        this.vendaRepository = vendaRepository;
        this.clienteRepository = clienteRepository;
        this.jogoRepository = jogoRepository;
    }

    public Cliente buscarCliente(Long clienteId){

        return clienteRepository.findById(clienteId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Cliente não encontrado."
                ));
    }

    public Jogo buscarJogoComEstoque(Long jogoId, Integer quantidadeSolicitada){

        if (quantidadeSolicitada == null || quantidadeSolicitada <= 0){
            throw new IllegalArgumentException(
                    "A quantidade solicitada deve ser maior que zero."
            );
        }

        Jogo jogo = jogoRepository.findById(jogoId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Jogo não encontrado"
                ));

        if (jogo.getQuantidadeEstoque() < quantidadeSolicitada){
            throw new IllegalArgumentException(
                   "Estoque insuficiente para o jogo: " + jogo.getNome()
            );
        }

        return jogo;
    }

    public BigDecimal calcularSubtotal(Jogo jogo, Integer quantidade){

        if (quantidade == null || quantidade <= 0) {
            throw new IllegalArgumentException(
                "A quantidade deve ser maior que zero."
            );
        }
        return jogo.getPreco().multiply(BigDecimal.valueOf(quantidade));
    }

    public BigDecimal calcularTotal(List<ItemVenda> itens){

        BigDecimal total = BigDecimal.ZERO;

        for (ItemVenda item : itens){
            total = total.add(item.getSubtotal());
        }

        return total;
    }
}
package br.com.gamestore.gamestore.service;

import java.math.BigDecimal;
import java.util.List;
import java.util.HashSet;
import java.util.Set;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.com.gamestore.gamestore.ClienteRepository;
import br.com.gamestore.gamestore.ItemVenda;
import br.com.gamestore.gamestore.Cliente;
import br.com.gamestore.gamestore.Jogo;
import br.com.gamestore.gamestore.JogoRepository;
import br.com.gamestore.gamestore.VendaRepository;
import br.com.gamestore.gamestore.Venda;
import br.com.gamestore.gamestore.dto.RegistrarVendaRequest;
import br.com.gamestore.gamestore.dto.ItemVendaRequest;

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

    public Cliente buscarCliente(Long clienteId) {

    if (clienteId == null) {
        throw new IllegalArgumentException("Selecione um cliente para registrar a venda.");
    }

    return clienteRepository.findById(clienteId)
            .orElseThrow(() -> new IllegalArgumentException("Cliente não encontrado."));
    }

    public Jogo buscarJogoComEstoque(Long jogoId, Integer quantidadeSolicitada) {

        if (jogoId == null) {
            throw new IllegalArgumentException(
                "Selecione um jogo para registrar a venda.");
        }

        if (quantidadeSolicitada == null || quantidadeSolicitada <= 0) {
            throw new IllegalArgumentException(
                    "A quantidade solicitada deve ser maior que zero.");
        }

        Jogo jogo = jogoRepository.findByIdComBloqueio(jogoId)
        .orElseThrow(() -> new IllegalArgumentException(
                "Jogo não encontrado."));

        if (jogo.getQuantidadeEstoque() < quantidadeSolicitada) {
            throw new IllegalArgumentException(
                    "Estoque insuficiente para o jogo: " + jogo.getNome());
        }

        return jogo;
    }

    public BigDecimal calcularSubtotal(Jogo jogo, Integer quantidade) {

        if (quantidade == null || quantidade <= 0) {
            throw new IllegalArgumentException(
                    "A quantidade deve ser maior que zero.");
        }
        return jogo.getPreco().multiply(BigDecimal.valueOf(quantidade));
    }

    public BigDecimal calcularTotal(List<ItemVenda> itens) {

        BigDecimal total = BigDecimal.ZERO;

        for (ItemVenda item : itens) {
            total = total.add(item.getSubtotal());
        }

        return total;
    }

    @Transactional
    public Venda registrarVenda(
            RegistrarVendaRequest request,
            boolean pagamentoAprovado) {

        if (request == null || request.getItens() == null
                || request.getItens().isEmpty()) {
            throw new IllegalArgumentException(
                    "A venda precisa possuir pelo menos um item.");
        }

        Cliente cliente = buscarCliente(request.getClienteId());

        String formaPagamento = request.getFormaPagamento();

        if (formaPagamento == null
                || (!formaPagamento.equalsIgnoreCase("PIX")
                        && !formaPagamento.equalsIgnoreCase("CARTAO"))) {
            throw new IllegalArgumentException(
                    "Forma de pagamento inválida.");
        }

        Venda venda = new Venda();

        venda.setCliente(cliente);
        venda.setData(LocalDateTime.now());
        venda.setFormaPagamento(formaPagamento.toUpperCase());

        Set<Long> jogosIds = new HashSet<>();

        for (ItemVendaRequest itemRequest : request.getItens()) {

            if (itemRequest == null) {
                throw new IllegalArgumentException(
                "Existe um item inválido na venda.");
            }

            if (itemRequest.getJogoId() == null) {
                throw new IllegalArgumentException(
                "Selecione um jogo para registrar a venda.");
            }

            if (itemRequest.getQuantidade() == null
                    || itemRequest.getQuantidade() <= 0) {
                throw new IllegalArgumentException(
                      "A quantidade deve ser maior que zero.");
            }

            if (!jogosIds.add(itemRequest.getJogoId())) {
                throw new IllegalArgumentException(
                        "O mesmo jogo não pode aparecer duas vezes na venda.");
            }

            Jogo jogo = buscarJogoComEstoque(
                    itemRequest.getJogoId(),
                    itemRequest.getQuantidade());

            BigDecimal subtotal = calcularSubtotal(
                    jogo,
                    itemRequest.getQuantidade());

            ItemVenda item = new ItemVenda();

            item.setJogo(jogo);
            item.setQuantidade(itemRequest.getQuantidade());
            item.setPrecoUnitario(jogo.getPreco());
            item.setSubtotal(subtotal);

            venda.adicionarItem(item);
        }

        BigDecimal total = calcularTotal(venda.getItens());

        venda.setTotal(total);

        if (pagamentoAprovado) {

            venda.setStatus("APROVADA");

            for (ItemVenda item : venda.getItens()) {

                Jogo jogo = item.getJogo();

                jogo.setQuantidadeEstoque(
                        jogo.getQuantidadeEstoque() - item.getQuantidade());

                jogoRepository.save(jogo);
            }

        } else {
            venda.setStatus("RECUSADA");
        }

        return vendaRepository.save(venda);
    }
}
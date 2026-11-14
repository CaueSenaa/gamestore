
package br.com.gamestore.gamestore.controller;

import java.util.ArrayList;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import br.com.gamestore.gamestore.ClienteRepository;
import br.com.gamestore.gamestore.JogoRepository;
import br.com.gamestore.gamestore.VendaRepository;
import br.com.gamestore.gamestore.dto.ItemVendaRequest;
import br.com.gamestore.gamestore.dto.RegistrarVendaRequest;
import br.com.gamestore.gamestore.service.VendaService;

@Controller
public class VendaController {

    private final VendaService vendaService;
    private final VendaRepository vendaRepository;
    private final ClienteRepository clienteRepository;
    private final JogoRepository jogoRepository;

    public VendaController(
            VendaService vendaService,
            VendaRepository vendaRepository,
            ClienteRepository clienteRepository,
            JogoRepository jogoRepository) {

        this.vendaService = vendaService;
        this.vendaRepository = vendaRepository;
        this.clienteRepository = clienteRepository;
        this.jogoRepository = jogoRepository;
    }

    @GetMapping("/vendas/nova")
    public String novaVenda(Model model) {

        RegistrarVendaRequest request = new RegistrarVendaRequest();

        request.setItens(new ArrayList<>());
        request.getItens().add(new ItemVendaRequest());

        model.addAttribute("request", request);
        model.addAttribute("clientes", clienteRepository.findAll());
        model.addAttribute("jogos", jogoRepository.findAll());

        return "formulario-venda";
    }

    @PostMapping("/vendas/registrar")
    public String registrarVenda(
            @ModelAttribute RegistrarVendaRequest request,
            @RequestParam boolean pagamentoAprovado) {

        try {
            vendaService.registrarVenda(request, pagamentoAprovado);

            return "redirect:/vendas";

        } catch (IllegalArgumentException e) {
            return "redirect:/vendas";
        }
    }

    @GetMapping("/vendas")
    public String listarVendas(Model model) {

        model.addAttribute("vendas", vendaRepository.findAll());

        return "vendas";
    }
}

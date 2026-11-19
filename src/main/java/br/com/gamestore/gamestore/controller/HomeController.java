package br.com.gamestore.gamestore.controller;

import br.com.gamestore.gamestore.JogoRepository;
import br.com.gamestore.gamestore.ClienteRepository;
import br.com.gamestore.gamestore.VendaRepository;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    private final ClienteRepository clienteRepository;
    private final JogoRepository jogoRepository;
    private final VendaRepository vendaRepository;

    public HomeController(
            JogoRepository jogoRepository,
            ClienteRepository clienteRepository,
            VendaRepository vendaRepository) {

        this.jogoRepository = jogoRepository;
        this.clienteRepository = clienteRepository;
        this.vendaRepository = vendaRepository;
    }

    @GetMapping("/")
    public String exibirInicio(Model model) {

        model.addAttribute("ultimasVendas",
                vendaRepository.findTop5ByStatusOrderByDataDescIdDesc("APROVADA"));

        return "inicio";
    }

    @GetMapping("/dashboard")
    public String exibirDashboard(Model model) {

        model.addAttribute("totalJogos", jogoRepository.count());
        model.addAttribute("totalClientes", clienteRepository.count());

        model.addAttribute("totalVendas",
                vendaRepository.countByStatus("APROVADA"));

        model.addAttribute("faturamentoTotal",
                vendaRepository.somarTotalPorStatus("APROVADA"));

        return "dashboard";
    }

    @GetMapping("/configuracoes")
    public String exibirConfiguracoes() {
        return "configuracoes";
    }
}

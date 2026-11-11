package br.com.gamestore.gamestore.controller;

import br.com.gamestore.gamestore.JogoRepository;
import br.com.gamestore.gamestore.ClienteRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    private final JogoRepository jogoRepository;
    private final ClienteRepository clienteRepository;

    public HomeController(
            JogoRepository jogoRepository,
            ClienteRepository clienteRepository) {
        this.jogoRepository = jogoRepository;
        this.clienteRepository = clienteRepository;
    }

    @GetMapping("/")
    public String exibirDashboard(Model model) {

        model.addAttribute("totalJogos", jogoRepository.count());
        model.addAttribute("totalClientes", clienteRepository.count());

        return "dashboard";
    }
}


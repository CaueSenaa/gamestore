package br.com.gamestore.gamestore.controller;

import br.com.gamestore.gamestore.Jogo;
import br.com.gamestore.gamestore.JogoRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

import java.util.List;


@Controller 
public class JogoController {

    private final JogoRepository jogoRepository;

    public JogoController(JogoRepository jogoRepository){
        this.jogoRepository = jogoRepository;
    }

    @GetMapping("/jogos")
    public String listarJogos(Model model) {
        List<Jogo> jogos = jogoRepository.findAll();
        model.addAttribute("jogos", jogos);

        return "jogos";
    }

    @GetMapping("/jogos/novo")
    public String exibirFormulario(Model model) {
        model.addAttribute("jogo", new Jogo());

        return "formulario-jogo";
    }

    @PostMapping("/jogos/salvar")
    public String salvarJogo(@ModelAttribute Jogo jogo) {
        jogoRepository.save(jogo);
        
        return "redirect:/jogos";
    }
    
    
    
}





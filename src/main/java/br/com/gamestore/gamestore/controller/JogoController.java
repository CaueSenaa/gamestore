package br.com.gamestore.gamestore.controller;

import br.com.gamestore.gamestore.Jogo;
import br.com.gamestore.gamestore.JogoRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.validation.Valid;
import org.springframework.validation.BindingResult;

import java.util.List;




@Controller 
public class JogoController {

    private final JogoRepository jogoRepository;

    public JogoController(JogoRepository jogoRepository){
        this.jogoRepository = jogoRepository;
    }

    @GetMapping("/jogos")
    public String listarJogos(
            @RequestParam(defaultValue = "") String pesquisa,
            Model model) {

        List<Jogo> jogos;

        if (pesquisa.isBlank()){
            jogos = jogoRepository.findAll();
        } else {
            jogos = jogoRepository 

            .findByNomeContainingIgnoreCaseOrGeneroContainingIgnoreCaseOrPlataformaContainingIgnoreCase(pesquisa, pesquisa, pesquisa);
        }

        model.addAttribute("jogos", jogos);
        model.addAttribute("pesquisa", pesquisa);

        return "jogos";
    }

    @GetMapping("/jogos/novo")
    public String exibirFormulario(Model model) {
        model.addAttribute("jogo", new Jogo());

        return "formulario-jogo";
    }

    @GetMapping("/jogos/editar/{id}")
    public String exibirFormularioEdicao(@PathVariable Long id, Model model){
        Jogo jogo = jogoRepository.findById(id).orElse(null);

        if (jogo == null){
            return "redirect:/jogos";
        }

        model.addAttribute("jogo", jogo);

        return "formulario-jogo";
    }

    @PostMapping("/jogos/excluir/{id}")
    public String excluirJogo(@PathVariable Long id) {
        jogoRepository.deleteById(id);
        
        return "redirect:/jogos";
    }
    
    @PostMapping("/jogos/salvar")
    public String salvarJogo(
            @Valid @ModelAttribute Jogo jogo, 
            BindingResult resultado) {

        if (resultado.hasErrors()) {
            return "formulario-jogo";
        }
        
        jogoRepository.save(jogo);
        
        return "redirect:/jogos";
    }
    
    
    
}

           








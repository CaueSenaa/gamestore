package br.com.gamestore.gamestore.controller;

import br.com.gamestore.gamestore.ClienteRepository;
import br.com.gamestore.gamestore.Cliente;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.ui.Model;
import jakarta.validation.Valid;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;









@Controller 
public class ClienteController {

    private final ClienteRepository clienteRepository;

    public ClienteController(ClienteRepository clienteRepository){
        this.clienteRepository= clienteRepository;
    }

    @GetMapping("/clientes")
    public String listarClientes(Model model) {
        model.addAttribute("clientes", clienteRepository.findAll());
        return "clientes" ;
    }

    @GetMapping("/clientes/novo")
    public String novoCliente(Model model) {
        model.addAttribute("cliente", new Cliente());
        return "formulario-cliente";
    }
    
    @PostMapping("/clientes/salvar")
    public String salvarCliente(
        @Valid @ModelAttribute Cliente cliente,
        BindingResult resultado) {
       
        if(resultado.hasErrors()){
            return "formulario-cliente";
    }
    
    clienteRepository.save(cliente);

    return "redirect:/clientes";

    }

    @PostMapping("/clientes/atualizar")
    public String atualizarClientes(
        @Valid @ModelAttribute Cliente cliente, BindingResult resultado) {
        
        if (resultado.hasErrors()){
            return "formulario-cliente";
        }

        clienteRepository.save(cliente);

        return "redirect:/clientes";
    }
    
    @GetMapping("/clientes/editar/{id}")
    public String editarCliente(@PathVariable Long id, Model model) {

        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Cliente inválido:" + id));

        model.addAttribute("cliente", cliente);

        return "formulario-cliente";
    }
    
    @PostMapping("/clientes/excluir/{id}")
    public String excluirCliente(@PathVariable Long id){

        clienteRepository.deleteById(id);

        return "redirect:/clientes";

    }
    
}


    

package br.com.gamestore.gamestore.controller;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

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

        // Últimas vendas aprovadas
        model.addAttribute("ultimasVendas",
                vendaRepository.findTop5ByStatusOrderByDataDescIdDesc("APROVADA"));

        // Alertas de estoque
        model.addAttribute("estoqueZerado",
                jogoRepository.findByQuantidadeEstoque(0));

        model.addAttribute("estoqueBaixo",
                jogoRepository.findByQuantidadeEstoqueBetween(1, 3));

        // Notificações de vendas e clientes
        model.addAttribute("vendasRecentes",
                vendaRepository.findTop3ByStatusOrderByDataDescIdDesc("APROVADA"));

        model.addAttribute("clientesRecentes",
                clienteRepository.findTop3ByOrderByIdDesc());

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

        // Dados dos gráficos: últimos 6 meses
        YearMonth inicioMes = YearMonth.now().minusMonths(5);

        LocalDateTime inicio = inicioMes.atDay(1).atStartOfDay();

        List<Object[]> resultados = vendaRepository.buscarResumoMensal("APROVADA", inicio);

        // Organiza os resultados pelo mês
        Map<String, Object[]> dadosPorMes = new HashMap<>();

        for (Object[] resultado : resultados) {
            String mes = resultado[0].toString();
            dadosPorMes.put(mes, resultado);
        }

        // Listas que serão enviadas ao Dashboard
        List<String> meses = new ArrayList<>();
        List<Long> quantidadesVendas = new ArrayList<>();
        List<BigDecimal> faturamentosMensais = new ArrayList<>();

        DateTimeFormatter formatador = DateTimeFormatter.ofPattern("MMM/yy", new Locale("pt", "BR"));

        for (int i = 0; i < 6; i++) {

            YearMonth mesAtual = inicioMes.plusMonths(i);
            String chave = mesAtual.toString();

            Object[] dados = dadosPorMes.get(chave);

            meses.add(mesAtual.format(formatador));

            if (dados != null) {
                quantidadesVendas.add(((Number) dados[1]).longValue());

                faturamentosMensais.add(
                        new BigDecimal(dados[2].toString()));
            } else {
                quantidadesVendas.add(0L);
                faturamentosMensais.add(BigDecimal.ZERO);
            }
        }

        model.addAttribute("meses", meses);
        model.addAttribute("quantidadesVendas", quantidadesVendas);
        model.addAttribute("faturamentosMensais", faturamentosMensais);

        return "dashboard";
    }

    @GetMapping("/configuracoes")
    public String exibirConfiguracoes() {
        return "configuracoes";
    }
}

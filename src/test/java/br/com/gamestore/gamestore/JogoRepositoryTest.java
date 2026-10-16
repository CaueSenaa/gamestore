package br.com.gamestore.gamestore;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
class JogoRepositoryTest {

    @Autowired
    private JogoRepository jogoRepository;

    @Test
    void deveConectarAoRepositorioDeJogos() {
        assertNotNull(jogoRepository.findAll());
    }
}
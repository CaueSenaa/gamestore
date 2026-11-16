package br.com.gamestore.gamestore;

import java.util.List;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VendaRepository extends JpaRepository<Venda, Long> {

    @Override
    @EntityGraph(attributePaths = {"cliente", "itens", "itens.jogo"})
    List<Venda> findAll();

}

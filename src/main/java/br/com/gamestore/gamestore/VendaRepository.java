package br.com.gamestore.gamestore;

import java.util.List;
import java.math.BigDecimal;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface VendaRepository extends JpaRepository<Venda, Long> {

    @Override
    @EntityGraph(attributePaths = {"cliente", "itens", "itens.jogo"})
    List<Venda> findAll();

    long countByStatus(String status);

    @EntityGraph(attributePaths = {"cliente", "itens", "itens.jogo"})
    List<Venda> findTop5ByStatusOrderByDataDescIdDesc(String status);

    @EntityGraph(attributePaths = {"cliente"})
    List<Venda> findTop3ByStatusOrderByDataDescIdDesc(String status);


    @Query("SELECT COALESCE(SUM(v.total), 0) FROM Venda v WHERE v.status = :status")
    BigDecimal somarTotalPorStatus(@Param("status") String status);
}
package br.com.gamestore.gamestore;

import java.util.List;
import java.math.BigDecimal;
import java.time.LocalDateTime;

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

    @Query(value = """
        SELECT
            DATE_FORMAT(v.data, '%Y-%m') AS mes,
            COUNT(v.id) AS quantidade,
            COALESCE(SUM(v.total), 0) AS faturamento
        FROM venda v
        WHERE v.status = :status
          AND v.data >= :inicio
        GROUP BY DATE_FORMAT(v.data, '%Y-%m')
        ORDER BY mes
        """, nativeQuery = true)
        List<Object[]> buscarResumoMensal(
        @Param("status") String status,
        @Param("inicio") LocalDateTime inicio);
}
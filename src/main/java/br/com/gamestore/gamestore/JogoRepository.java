package br.com.gamestore.gamestore;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import jakarta.persistence.LockModeType;
import java.util.Optional;
import java.util.List;

public interface JogoRepository extends JpaRepository<Jogo, Long> {

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT j FROM Jogo j WHERE j.id = :id")
    Optional<Jogo> findByIdComBloqueio(@Param("id") Long id);

    List<Jogo>
    findByNomeContainingIgnoreCaseOrGeneroContainingIgnoreCaseOrPlataformaContainingIgnoreCase(
                     String nome,
                     String genero,
                     String plataforma
    );

    List<Jogo> findByQuantidadeEstoque(Integer quantidadeEstoque);

    List<Jogo> findByQuantidadeEstoqueBetween(Integer minimo, Integer maximo);

}
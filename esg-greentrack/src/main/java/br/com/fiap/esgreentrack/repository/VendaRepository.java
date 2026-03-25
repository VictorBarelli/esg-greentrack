package br.com.fiap.esgreentrack.repository;

import br.com.fiap.esgreentrack.model.Venda;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface VendaRepository extends JpaRepository<Venda, Long> {

    List<Venda> findByAno(Integer ano);

    List<Venda> findByMesAndAno(Integer mes, Integer ano);

    List<Venda> findByServicoId(Long servicoId);

    @Query("SELECT COALESCE(SUM(v.valorTotal), 0) FROM Venda v WHERE v.ano = :ano")
    BigDecimal sumValorTotalByAno(@Param("ano") Integer ano);

    @Query("SELECT COALESCE(SUM(v.valorTotal), 0) FROM Venda v WHERE v.mes = :mes AND v.ano = :ano")
    BigDecimal sumValorTotalByMesAndAno(@Param("mes") Integer mes, @Param("ano") Integer ano);

    @Query("SELECT COALESCE(SUM(v.quantidade), 0) FROM Venda v WHERE v.servico.id = :servicoId AND v.ano = :ano")
    Integer sumQuantidadeByServicoAndAno(@Param("servicoId") Long servicoId, @Param("ano") Integer ano);
}

package br.com.fiap.esgreentrack.repository;

import br.com.fiap.esgreentrack.model.ProjecaoFinanceira;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProjecaoFinanceiraRepository extends JpaRepository<ProjecaoFinanceira, Long> {

    Optional<ProjecaoFinanceira> findByAno(Integer ano);

    List<ProjecaoFinanceira> findAllByOrderByAnoAsc();
}

package br.com.fiap.esgreentrack.repository;

import br.com.fiap.esgreentrack.model.Servico;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ServicoRepository extends JpaRepository<Servico, Long> {

    List<Servico> findByCategoria(Servico.CategoriaServico categoria);

    boolean existsByNome(String nome);
}

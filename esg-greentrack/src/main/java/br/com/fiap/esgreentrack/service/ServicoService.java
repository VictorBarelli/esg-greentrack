package br.com.fiap.esgreentrack.service;

import br.com.fiap.esgreentrack.dto.ServicoDTO;
import br.com.fiap.esgreentrack.exception.BusinessException;
import br.com.fiap.esgreentrack.exception.ResourceNotFoundException;
import br.com.fiap.esgreentrack.model.Servico;
import br.com.fiap.esgreentrack.repository.ServicoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ServicoService {

    private final ServicoRepository repository;

    public List<ServicoDTO> listarTodos() {
        return repository.findAll().stream()
                .map(ServicoDTO::fromEntity)
                .toList();
    }

    public List<ServicoDTO> listarPorCategoria(Servico.CategoriaServico categoria) {
        return repository.findByCategoria(categoria).stream()
                .map(ServicoDTO::fromEntity)
                .toList();
    }

    public ServicoDTO buscarPorId(Long id) {
        return repository.findById(id)
                .map(ServicoDTO::fromEntity)
                .orElseThrow(() -> new ResourceNotFoundException("Servico nao encontrado: " + id));
    }

    @Transactional
    public ServicoDTO criar(ServicoDTO dto) {
        if (repository.existsByNome(dto.getNome())) {
            throw new BusinessException("Ja existe um servico com o nome: " + dto.getNome());
        }
        Servico salvo = repository.save(dto.toEntity());
        return ServicoDTO.fromEntity(salvo);
    }

    @Transactional
    public ServicoDTO atualizar(Long id, ServicoDTO dto) {
        Servico existente = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Servico nao encontrado: " + id));
        existente.setNome(dto.getNome());
        existente.setDescricao(dto.getDescricao());
        existente.setPrecoUnitario(dto.getPrecoUnitario());
        existente.setCustoUnitario(dto.getCustoUnitario());
        existente.setCategoria(dto.getCategoria());
        return ServicoDTO.fromEntity(repository.save(existente));
    }

    @Transactional
    public void deletar(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Servico nao encontrado: " + id);
        }
        repository.deleteById(id);
    }
}

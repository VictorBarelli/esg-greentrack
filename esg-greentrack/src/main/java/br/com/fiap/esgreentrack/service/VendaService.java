package br.com.fiap.esgreentrack.service;

import br.com.fiap.esgreentrack.dto.VendaDTO;
import br.com.fiap.esgreentrack.exception.ResourceNotFoundException;
import br.com.fiap.esgreentrack.model.Servico;
import br.com.fiap.esgreentrack.model.Venda;
import br.com.fiap.esgreentrack.repository.ServicoRepository;
import br.com.fiap.esgreentrack.repository.VendaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class VendaService {

    private final VendaRepository vendaRepository;
    private final ServicoRepository servicoRepository;

    public List<VendaDTO> listarTodas() {
        return vendaRepository.findAll().stream()
                .map(VendaDTO::fromEntity)
                .toList();
    }

    public List<VendaDTO> listarPorAno(Integer ano) {
        return vendaRepository.findByAno(ano).stream()
                .map(VendaDTO::fromEntity)
                .toList();
    }

    public List<VendaDTO> listarPorMesEAno(Integer mes, Integer ano) {
        return vendaRepository.findByMesAndAno(mes, ano).stream()
                .map(VendaDTO::fromEntity)
                .toList();
    }

    public VendaDTO buscarPorId(Long id) {
        return vendaRepository.findById(id)
                .map(VendaDTO::fromEntity)
                .orElseThrow(() -> new ResourceNotFoundException("Venda nao encontrada: " + id));
    }

    public BigDecimal totalVendasPorAno(Integer ano) {
        return vendaRepository.sumValorTotalByAno(ano);
    }

    public BigDecimal totalVendasPorMesEAno(Integer mes, Integer ano) {
        return vendaRepository.sumValorTotalByMesAndAno(mes, ano);
    }

    @Transactional
    public VendaDTO registrar(VendaDTO dto) {
        Servico servico = servicoRepository.findById(dto.getServicoId())
                .orElseThrow(() -> new ResourceNotFoundException("Servico nao encontrado: " + dto.getServicoId()));

        Venda venda = Venda.builder()
                .servico(servico)
                .mes(dto.getMes())
                .ano(dto.getAno())
                .quantidade(dto.getQuantidade())
                .build();

        return VendaDTO.fromEntity(vendaRepository.save(venda));
    }

    @Transactional
    public VendaDTO atualizar(Long id, VendaDTO dto) {
        Venda venda = vendaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Venda nao encontrada: " + id));
        Servico servico = servicoRepository.findById(dto.getServicoId())
                .orElseThrow(() -> new ResourceNotFoundException("Servico nao encontrado: " + dto.getServicoId()));

        venda.setServico(servico);
        venda.setMes(dto.getMes());
        venda.setAno(dto.getAno());
        venda.setQuantidade(dto.getQuantidade());
        return VendaDTO.fromEntity(vendaRepository.save(venda));
    }

    @Transactional
    public void deletar(Long id) {
        if (!vendaRepository.existsById(id)) {
            throw new ResourceNotFoundException("Venda nao encontrada: " + id);
        }
        vendaRepository.deleteById(id);
    }
}

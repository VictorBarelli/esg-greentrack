package br.com.fiap.esgreentrack.service;

import br.com.fiap.esgreentrack.dto.ResumoFinanceiroDTO;
import br.com.fiap.esgreentrack.exception.ResourceNotFoundException;
import br.com.fiap.esgreentrack.model.ProjecaoFinanceira;
import br.com.fiap.esgreentrack.repository.ProjecaoFinanceiraRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProjecaoFinanceiraService {

    private final ProjecaoFinanceiraRepository repository;

    public List<ProjecaoFinanceira> listarTodas() {
        return repository.findAllByOrderByAnoAsc();
    }

    public ProjecaoFinanceira buscarPorAno(Integer ano) {
        return repository.findByAno(ano)
                .orElseThrow(() -> new ResourceNotFoundException("Projecao nao encontrada para o ano: " + ano));
    }

    public ProjecaoFinanceira buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Projecao nao encontrada: " + id));
    }

    @Transactional
    public ProjecaoFinanceira salvar(ProjecaoFinanceira projecao) {
        calcularDerivativos(projecao);
        return repository.save(projecao);
    }

    @Transactional
    public ProjecaoFinanceira atualizar(Long id, ProjecaoFinanceira projecao) {
        ProjecaoFinanceira existente = buscarPorId(id);
        projecao.setId(existente.getId());
        calcularDerivativos(projecao);
        return repository.save(projecao);
    }

    @Transactional
    public void deletar(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Projecao nao encontrada: " + id);
        }
        repository.deleteById(id);
    }

    public ResumoFinanceiroDTO gerarResumo() {
        List<ProjecaoFinanceira> projecoes = repository.findAllByOrderByAnoAsc();

        BigDecimal receitaTotal = projecoes.stream()
                .map(p -> p.getReceitaBruta() != null ? p.getReceitaBruta() : BigDecimal.ZERO)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal lucroTotal = projecoes.stream()
                .map(p -> p.getLucroLiquido() != null ? p.getLucroLiquido() : BigDecimal.ZERO)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal fluxoTotal = projecoes.stream()
                .map(p -> p.getFluxoCaixa() != null ? p.getFluxoCaixa() : BigDecimal.ZERO)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        List<ResumoFinanceiroDTO.ProjecaoAnualDTO> anuais = projecoes.stream()
                .map(p -> ResumoFinanceiroDTO.ProjecaoAnualDTO.builder()
                        .ano(p.getAno())
                        .receitaBruta(p.getReceitaBruta())
                        .lucroLiquido(p.getLucroLiquido())
                        .fluxoCaixa(p.getFluxoCaixa())
                        .percentualCrescimento(p.getPercentualCrescimentoVendas())
                        .build())
                .toList();

        return ResumoFinanceiroDTO.builder()
                .receitaBrutaTotal(receitaTotal)
                .lucroLiquidoTotal(lucroTotal)
                .fluxoCaixaTotal(fluxoTotal)
                .taxaInternaRetorno(328.0)
                .projecoesPorAno(anuais)
                .build();
    }

    private void calcularDerivativos(ProjecaoFinanceira p) {

        if (p.getReceitaBruta() != null) {
            p.setImpostos(p.getReceitaBruta()
                    .multiply(BigDecimal.valueOf(0.05))
                    .setScale(2, RoundingMode.HALF_UP));

            p.setReceitaLiquida(p.getReceitaBruta()
                    .subtract(p.getImpostos())
                    .setScale(2, RoundingMode.HALF_UP));
        }


        BigDecimal receita = p.getReceitaLiquida() != null ? p.getReceitaLiquida() : BigDecimal.ZERO;
        BigDecimal custo = p.getCustoMercadorias() != null ? p.getCustoMercadorias() : BigDecimal.ZERO;
        BigDecimal despesas = p.getDespesasOperacionais() != null ? p.getDespesasOperacionais() : BigDecimal.ZERO;
        BigDecimal resultadoAntesIR = receita.subtract(custo).subtract(despesas);
        p.setResultadoAntesIR(resultadoAntesIR.setScale(2, RoundingMode.HALF_UP));


        BigDecimal ir = resultadoAntesIR.compareTo(BigDecimal.ZERO) > 0
                ? resultadoAntesIR.multiply(BigDecimal.valueOf(0.25)).setScale(2, RoundingMode.HALF_UP)
                : BigDecimal.ZERO;
        p.setImpostoRenda(ir);
        p.setLucroLiquido(resultadoAntesIR.subtract(ir).setScale(2, RoundingMode.HALF_UP));


        p.setFluxoCaixa(p.getLucroLiquido()
                .add(BigDecimal.valueOf(1000))
                .setScale(2, RoundingMode.HALF_UP));
    }
}

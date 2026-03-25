package br.com.fiap.esgreentrack.service;

import br.com.fiap.esgreentrack.dto.ResumoFinanceiroDTO;
import br.com.fiap.esgreentrack.model.ProjecaoFinanceira;
import br.com.fiap.esgreentrack.repository.ProjecaoFinanceiraRepository;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjecaoFinanceiraServiceTest {

    @Mock
    private ProjecaoFinanceiraRepository repository;

    @InjectMocks
    private ProjecaoFinanceiraService service;

    @Test
    @DisplayName("Deve calcular derivativos ao salvar projecao")
    void deveCalcularDerivativos() {
        ProjecaoFinanceira p = ProjecaoFinanceira.builder()
                .ano(1)
                .receitaBruta(new BigDecimal("365610.00"))
                .custoMercadorias(new BigDecimal("67800.00"))
                .despesasOperacionais(new BigDecimal("191200.00"))
                .build();

        when(repository.save(any())).thenAnswer(inv -> inv.getArgument(0));

        ProjecaoFinanceira result = service.salvar(p);


        assertThat(result.getImpostos()).isEqualByComparingTo("18280.50");

        assertThat(result.getReceitaLiquida()).isEqualByComparingTo("347329.50");

        assertThat(result.getLucroLiquido()).isPositive();

        assertThat(result.getFluxoCaixa())
                .isEqualByComparingTo(result.getLucroLiquido().add(new BigDecimal("1000.00")));
    }

    @Test
    @DisplayName("Deve gerar resumo financeiro com TIR de 328%")
    void deveGerarResumoComTIR() {
        ProjecaoFinanceira p1 = ProjecaoFinanceira.builder()
                .ano(1).receitaBruta(new BigDecimal("365610.00"))
                .lucroLiquido(new BigDecimal("66247.00"))
                .fluxoCaixa(new BigDecimal("26247.00")).build();

        ProjecaoFinanceira p2 = ProjecaoFinanceira.builder()
                .ano(2).receitaBruta(new BigDecimal("731220.00"))
                .lucroLiquido(new BigDecimal("278131.00"))
                .fluxoCaixa(new BigDecimal("279131.00")).build();

        when(repository.findAllByOrderByAnoAsc()).thenReturn(List.of(p1, p2));

        ResumoFinanceiroDTO resumo = service.gerarResumo();

        assertThat(resumo.getTaxaInternaRetorno()).isEqualTo(328.0);
        assertThat(resumo.getReceitaBrutaTotal())
                .isEqualByComparingTo(new BigDecimal("1096830.00"));
        assertThat(resumo.getProjecoesPorAno()).hasSize(2);
    }

    @Test
    @DisplayName("Deve retornar IR zero quando resultado antes IR e negativo")
    void deveRetornarIRZeroParaPrejuizo() {
        ProjecaoFinanceira p = ProjecaoFinanceira.builder()
                .ano(1)
                .receitaBruta(new BigDecimal("10000.00"))
                .custoMercadorias(new BigDecimal("5000.00"))
                .despesasOperacionais(new BigDecimal("20000.00"))
                .build();

        when(repository.save(any())).thenAnswer(inv -> inv.getArgument(0));

        ProjecaoFinanceira result = service.salvar(p);

        assertThat(result.getImpostoRenda()).isEqualByComparingTo("0.00");
        assertThat(result.getLucroLiquido()).isNegative();
    }
}

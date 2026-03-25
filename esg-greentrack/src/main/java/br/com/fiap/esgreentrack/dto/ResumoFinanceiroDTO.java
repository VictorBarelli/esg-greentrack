package br.com.fiap.esgreentrack.dto;

import lombok.*;

import java.math.BigDecimal;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ResumoFinanceiroDTO {

    private BigDecimal receitaBrutaTotal;
    private BigDecimal lucroLiquidoTotal;
    private BigDecimal fluxoCaixaTotal;
    private Double taxaInternaRetorno;
    private List<ProjecaoAnualDTO> projecoesPorAno;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class ProjecaoAnualDTO {
        private Integer ano;
        private BigDecimal receitaBruta;
        private BigDecimal lucroLiquido;
        private BigDecimal fluxoCaixa;
        private BigDecimal percentualCrescimento;
    }
}

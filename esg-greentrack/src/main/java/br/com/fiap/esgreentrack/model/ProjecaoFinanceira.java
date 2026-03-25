package br.com.fiap.esgreentrack.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "projecoes_financeiras")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProjecaoFinanceira {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @Min(value = 1, message = "Ano deve ser positivo")
    @Column(nullable = false, unique = true)
    private Integer ano;

    @Column(name = "receita_bruta", precision = 14, scale = 2)
    private BigDecimal receitaBruta;

    @Column(name = "impostos", precision = 14, scale = 2)
    private BigDecimal impostos;

    @Column(name = "receita_liquida", precision = 14, scale = 2)
    private BigDecimal receitaLiquida;

    @Column(name = "custo_mercadorias", precision = 14, scale = 2)
    private BigDecimal custoMercadorias;

    @Column(name = "despesas_operacionais", precision = 14, scale = 2)
    private BigDecimal despesasOperacionais;

    @Column(name = "resultado_antes_ir", precision = 14, scale = 2)
    private BigDecimal resultadoAntesIR;

    @Column(name = "imposto_renda", precision = 14, scale = 2)
    private BigDecimal impostoRenda;

    @Column(name = "lucro_liquido", precision = 14, scale = 2)
    private BigDecimal lucroLiquido;

    @Column(name = "fluxo_caixa", precision = 14, scale = 2)
    private BigDecimal fluxoCaixa;

    @Column(name = "percentual_crescimento_vendas", precision = 5, scale = 2)
    private BigDecimal percentualCrescimentoVendas;
}

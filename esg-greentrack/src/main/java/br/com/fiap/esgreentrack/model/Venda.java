package br.com.fiap.esgreentrack.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "vendas")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Venda {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "servico_id", nullable = false)
    @NotNull(message = "Servico e obrigatorio")
    private Servico servico;

    @NotNull
    @Min(value = 1, message = "Mes deve ser entre 1 e 12")
    @Max(value = 12, message = "Mes deve ser entre 1 e 12")
    @Column(nullable = false)
    private Integer mes;

    @NotNull
    @Min(value = 2024, message = "Ano invalido")
    @Column(nullable = false)
    private Integer ano;

    @NotNull
    @Min(value = 0, message = "Quantidade nao pode ser negativa")
    @Column(nullable = false)
    private Integer quantidade;

    @Column(name = "valor_total", precision = 12, scale = 2)
    private BigDecimal valorTotal;

    @PrePersist
    @PreUpdate
    private void calcularValorTotal() {
        if (servico != null && quantidade != null) {
            this.valorTotal = servico.getPrecoUnitario()
                    .multiply(BigDecimal.valueOf(quantidade));
        }
    }
}

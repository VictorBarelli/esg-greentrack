package br.com.fiap.esgreentrack.dto;

import br.com.fiap.esgreentrack.model.Venda;
import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VendaDTO {

    private Long id;

    @NotNull(message = "ID do servico e obrigatorio")
    private Long servicoId;

    private String servicoNome;

    @NotNull
    @Min(1) @Max(12)
    private Integer mes;

    @NotNull
    @Min(2024)
    private Integer ano;

    @NotNull
    @Min(0)
    private Integer quantidade;

    private BigDecimal valorTotal;

    public static VendaDTO fromEntity(Venda v) {
        return VendaDTO.builder()
                .id(v.getId())
                .servicoId(v.getServico().getId())
                .servicoNome(v.getServico().getNome())
                .mes(v.getMes())
                .ano(v.getAno())
                .quantidade(v.getQuantidade())
                .valorTotal(v.getValorTotal())
                .build();
    }
}

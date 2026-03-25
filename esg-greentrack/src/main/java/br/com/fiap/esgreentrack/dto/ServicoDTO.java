package br.com.fiap.esgreentrack.dto;

import br.com.fiap.esgreentrack.model.Servico;
import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ServicoDTO {

    private Long id;

    @NotBlank(message = "Nome e obrigatorio")
    private String nome;

    private String descricao;

    @NotNull(message = "Preco unitario e obrigatorio")
    @DecimalMin(value = "0.01", message = "Preco deve ser maior que zero")
    private BigDecimal precoUnitario;

    @NotNull(message = "Custo unitario e obrigatorio")
    @DecimalMin(value = "0.0", message = "Custo nao pode ser negativo")
    private BigDecimal custoUnitario;

    @NotNull(message = "Categoria e obrigatoria")
    private Servico.CategoriaServico categoria;

    public static ServicoDTO fromEntity(Servico s) {
        return ServicoDTO.builder()
                .id(s.getId())
                .nome(s.getNome())
                .descricao(s.getDescricao())
                .precoUnitario(s.getPrecoUnitario())
                .custoUnitario(s.getCustoUnitario())
                .categoria(s.getCategoria())
                .build();
    }

    public Servico toEntity() {
        return Servico.builder()
                .nome(this.nome)
                .descricao(this.descricao)
                .precoUnitario(this.precoUnitario)
                .custoUnitario(this.custoUnitario)
                .categoria(this.categoria)
                .build();
    }
}

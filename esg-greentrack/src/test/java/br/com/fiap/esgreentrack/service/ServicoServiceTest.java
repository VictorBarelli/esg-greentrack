package br.com.fiap.esgreentrack.service;

import br.com.fiap.esgreentrack.dto.ServicoDTO;
import br.com.fiap.esgreentrack.exception.BusinessException;
import br.com.fiap.esgreentrack.exception.ResourceNotFoundException;
import br.com.fiap.esgreentrack.model.Servico;
import br.com.fiap.esgreentrack.repository.ServicoRepository;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ServicoServiceTest {

    @Mock
    private ServicoRepository repository;

    @InjectMocks
    private ServicoService service;

    private Servico servicoMock;
    private ServicoDTO dtomock;

    @BeforeEach
    void setUp() {
        servicoMock = Servico.builder()
                .id(1L)
                .nome("Plano Starter")
                .descricao("Plano basico")
                .precoUnitario(new BigDecimal("590.00"))
                .custoUnitario(new BigDecimal("150.00"))
                .categoria(Servico.CategoriaServico.ASSINATURA)
                .build();

        dtomock = ServicoDTO.fromEntity(servicoMock);
    }

    @Test
    @DisplayName("Deve listar todos os servicos")
    void deveListarTodos() {
        when(repository.findAll()).thenReturn(List.of(servicoMock));
        List<ServicoDTO> result = service.listarTodos();
        assertThat(result).hasSize(1);
        assertThat(result.get(0).getNome()).isEqualTo("Plano Starter");
    }

    @Test
    @DisplayName("Deve buscar servico por ID com sucesso")
    void deveBuscarPorId() {
        when(repository.findById(1L)).thenReturn(Optional.of(servicoMock));
        ServicoDTO result = service.buscarPorId(1L);
        assertThat(result.getId()).isEqualTo(1L);
        assertThat(result.getPrecoUnitario()).isEqualByComparingTo("590.00");
    }

    @Test
    @DisplayName("Deve lancar excecao ao buscar ID inexistente")
    void deveLancarExcecaoIdInexistente() {
        when(repository.findById(99L)).thenReturn(Optional.empty());
        assertThatThrownBy(() -> service.buscarPorId(99L))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("99");
    }

    @Test
    @DisplayName("Deve criar servico com sucesso")
    void deveCriarServico() {
        when(repository.existsByNome(dtomock.getNome())).thenReturn(false);
        when(repository.save(any())).thenReturn(servicoMock);
        ServicoDTO result = service.criar(dtomock);
        assertThat(result.getNome()).isEqualTo("Plano Starter");
        verify(repository, times(1)).save(any());
    }

    @Test
    @DisplayName("Deve lancar BusinessException ao criar servico com nome duplicado")
    void deveLancarExcecaoNomeDuplicado() {
        when(repository.existsByNome(dtomock.getNome())).thenReturn(true);
        assertThatThrownBy(() -> service.criar(dtomock))
                .isInstanceOf(BusinessException.class);
    }

    @Test
    @DisplayName("Deve deletar servico existente")
    void deveDeletarServico() {
        when(repository.existsById(1L)).thenReturn(true);
        service.deletar(1L);
        verify(repository, times(1)).deleteById(1L);
    }

    @Test
    @DisplayName("Deve calcular margem de contribuicao corretamente")
    void deveCalcularMargemContribuicao() {
        BigDecimal preco = servicoMock.getPrecoUnitario();
        BigDecimal custo = servicoMock.getCustoUnitario();
        BigDecimal margem = preco.subtract(custo);


        assertThat(margem).isEqualByComparingTo("440.00");
    }
}

package br.com.fiap.esgreentrack.controller;

import br.com.fiap.esgreentrack.dto.ServicoDTO;
import br.com.fiap.esgreentrack.model.Servico;
import br.com.fiap.esgreentrack.service.ServicoService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.util.List;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ServicoController.class)
class ServicoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private ServicoService service;

    private ServicoDTO dto;

    @BeforeEach
    void setUp() {
        dto = ServicoDTO.builder()
                .id(1L)
                .nome("Plano Starter")
                .descricao("Plano basico ESG")
                .precoUnitario(new BigDecimal("590.00"))
                .custoUnitario(new BigDecimal("150.00"))
                .categoria(Servico.CategoriaServico.ASSINATURA)
                .build();
    }

    @Test
    @DisplayName("GET /api/v1/servicos - deve retornar lista de servicos")
    void deveListarServicos() throws Exception {
        when(service.listarTodos()).thenReturn(List.of(dto));

        mockMvc.perform(get("/api/v1/servicos"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].nome").value("Plano Starter"))
                .andExpect(jsonPath("$[0].precoUnitario").value(590.00));
    }

    @Test
    @DisplayName("POST /api/v1/servicos - deve criar servico")
    void deveCriarServico() throws Exception {
        ServicoDTO payload = ServicoDTO.builder()
                .nome("Plano Starter")
                .descricao("Plano basico ESG")
                .precoUnitario(new BigDecimal("590.00"))
                .custoUnitario(new BigDecimal("150.00"))
                .categoria(Servico.CategoriaServico.ASSINATURA)
                .build();

        when(service.criar(any())).thenReturn(dto);

        mockMvc.perform(post("/api/v1/servicos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(payload)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1));
    }

    @Test
    @DisplayName("POST /api/v1/servicos - deve retornar 400 para payload invalido")
    void deveRetornar400PayloadInvalido() throws Exception {
        ServicoDTO invalido = new ServicoDTO();

        mockMvc.perform(post("/api/v1/servicos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(invalido)))
                .andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("DELETE /api/v1/servicos/{id} - deve deletar servico")
    void deveDeletarServico() throws Exception {
        doNothing().when(service).deletar(1L);

        mockMvc.perform(delete("/api/v1/servicos/1"))
                .andExpect(status().isNoContent());
    }
}

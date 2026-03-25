package br.com.fiap.esgreentrack.controller;

import br.com.fiap.esgreentrack.dto.VendaDTO;
import br.com.fiap.esgreentrack.service.VendaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/vendas")
@RequiredArgsConstructor
public class VendaController {

    private final VendaService service;

    @GetMapping
    public ResponseEntity<List<VendaDTO>> listar(
            @RequestParam(required = false) Integer mes,
            @RequestParam(required = false) Integer ano) {

        List<VendaDTO> lista;
        if (mes != null && ano != null) {
            lista = service.listarPorMesEAno(mes, ano);
        } else if (ano != null) {
            lista = service.listarPorAno(ano);
        } else {
            lista = service.listarTodas();
        }
        return ResponseEntity.ok(lista);
    }

    @GetMapping("/{id}")
    public ResponseEntity<VendaDTO> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @GetMapping("/total")
    public ResponseEntity<Map<String, BigDecimal>> totalVendas(
            @RequestParam Integer ano,
            @RequestParam(required = false) Integer mes) {
        BigDecimal total = mes != null
                ? service.totalVendasPorMesEAno(mes, ano)
                : service.totalVendasPorAno(ano);
        return ResponseEntity.ok(Map.of("total", total));
    }

    @PostMapping
    public ResponseEntity<VendaDTO> registrar(@Valid @RequestBody VendaDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.registrar(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<VendaDTO> atualizar(
            @PathVariable Long id, @Valid @RequestBody VendaDTO dto) {
        return ResponseEntity.ok(service.atualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        service.deletar(id);
        return ResponseEntity.noContent().build();
    }
}

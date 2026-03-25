package br.com.fiap.esgreentrack.controller;

import br.com.fiap.esgreentrack.dto.ResumoFinanceiroDTO;
import br.com.fiap.esgreentrack.model.ProjecaoFinanceira;
import br.com.fiap.esgreentrack.service.ProjecaoFinanceiraService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/projecoes")
@RequiredArgsConstructor
public class ProjecaoFinanceiraController {

    private final ProjecaoFinanceiraService service;

    @GetMapping
    public ResponseEntity<List<ProjecaoFinanceira>> listar() {
        return ResponseEntity.ok(service.listarTodas());
    }

    @GetMapping("/resumo")
    public ResponseEntity<ResumoFinanceiroDTO> resumo() {
        return ResponseEntity.ok(service.gerarResumo());
    }

    @GetMapping("/ano/{ano}")
    public ResponseEntity<ProjecaoFinanceira> buscarPorAno(@PathVariable Integer ano) {
        return ResponseEntity.ok(service.buscarPorAno(ano));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProjecaoFinanceira> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<ProjecaoFinanceira> criar(@Valid @RequestBody ProjecaoFinanceira projecao) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.salvar(projecao));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProjecaoFinanceira> atualizar(
            @PathVariable Long id, @Valid @RequestBody ProjecaoFinanceira projecao) {
        return ResponseEntity.ok(service.atualizar(id, projecao));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        service.deletar(id);
        return ResponseEntity.noContent().build();
    }
}

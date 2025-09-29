package br.com.partidasfutebol.apipartidadefutebol.controller;

import br.com.partidasfutebol.apipartidadefutebol.dto.EstadioDto;
import br.com.partidasfutebol.apipartidadefutebol.model.EstadioModel;
import br.com.partidasfutebol.apipartidadefutebol.service.EstadioService;
import br.com.partidasfutebol.apipartidadefutebol.util.ApiResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/estadios")
public class EstadioController {

    @Autowired
    private EstadioService estadioService;

    @PostMapping
    public ResponseEntity<?> criarEstadio(@RequestBody EstadioDto dto) {
        ApiResult<EstadioDto> result = estadioService.salvar(dto);
        return ResponseEntity.status(result.getStatus()).body(result.isSuccess() ? result.getData() : result.getMessage());
    }

    @GetMapping
    public ResponseEntity<List<EstadioModel>> listarEstadios() {
        return ResponseEntity.ok(estadioService.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> obterEstadio(@PathVariable Long id) {
        EstadioModel estadio = estadioService.obterPorId(id);
        if (estadio == null) {
            return ResponseEntity.status(404).body("Estádio não encontrado");
        }
        return ResponseEntity.ok(estadio);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> atualizarEstadio(@PathVariable Long id, @RequestBody EstadioDto dto) {
        ApiResult<EstadioDto> result = estadioService.atualizar(id, dto);
        return ResponseEntity.status(result.getStatus()).body(result.isSuccess() ? result.getData() : result.getMessage());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deletarEstadio(@PathVariable Long id) {
        ApiResult<Void> result = estadioService.deletar(id);
        return ResponseEntity.status(result.getStatus()).body(result.isSuccess() ? null : result.getMessage());
    }
}

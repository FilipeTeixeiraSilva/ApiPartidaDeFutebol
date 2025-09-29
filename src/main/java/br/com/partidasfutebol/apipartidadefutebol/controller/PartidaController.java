package br.com.partidasfutebol.apipartidadefutebol.controller;

import br.com.partidasfutebol.apipartidadefutebol.dto.PartidaDto;
import br.com.partidasfutebol.apipartidadefutebol.model.PartidaModel;
import br.com.partidasfutebol.apipartidadefutebol.service.PartidaService;
import br.com.partidasfutebol.apipartidadefutebol.util.ApiResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/partidas")
public class PartidaController {

    @Autowired
    private PartidaService partidaService;

    @PostMapping
    public ResponseEntity<?> criarPartida(@RequestBody PartidaDto dto) {
        ApiResult<PartidaDto> result = partidaService.salvar(dto);
        return ResponseEntity.status(result.getStatus()).body(result.isSuccess() ? result.getData() : result.getMessage());
    }

    @GetMapping
    public ResponseEntity<List<PartidaModel>> listarPartidas() {
        return ResponseEntity.ok(partidaService.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> obterPartida(@PathVariable Long id) {
        PartidaModel partida = partidaService.obterPorId(id);
        if (partida == null) {
            return ResponseEntity.status(404).body("Partida não encontrada");
        }
        return ResponseEntity.ok(partida);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> atualizarPartida(@PathVariable Long id, @RequestBody PartidaDto dto) {
        ApiResult<PartidaDto> result = partidaService.atualizar(id, dto);
        return ResponseEntity.status(result.getStatus()).body(result.isSuccess() ? result.getData() : result.getMessage());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deletarPartida(@PathVariable Long id) {
        ApiResult<Void> result = partidaService.deletar(id);
        return ResponseEntity.status(result.getStatus()).body(result.isSuccess() ? null : result.getMessage());
    }
}

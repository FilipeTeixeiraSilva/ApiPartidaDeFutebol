package br.com.partidasfutebol.apipartidadefutebol.controller;

import br.com.partidasfutebol.apipartidadefutebol.dto.ClubeDto;
import br.com.partidasfutebol.apipartidadefutebol.model.ClubeModel;
import br.com.partidasfutebol.apipartidadefutebol.service.ClubeService;
import br.com.partidasfutebol.apipartidadefutebol.util.ApiResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/clubes")
public class ClubeController {

    @Autowired
    private ClubeService clubeService;

    @PostMapping
    public ResponseEntity<?> criarClube(@RequestBody ClubeDto clubeDto) {
        ApiResult<ClubeDto> result = clubeService.salvar(clubeDto);
        return ResponseEntity.status(result.getStatus()).body(result.isSuccess() ? result.getData() : result.getMessage());
    }

    @GetMapping
    public ResponseEntity<List<ClubeModel>> listarClubes() {
        return ResponseEntity.ok(clubeService.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> obterClube(@PathVariable Long id) {
        ClubeModel clube = clubeService.obterPorId(id);
        if (clube == null) {
            return ResponseEntity.status(404).body("Clube não encontrado");
        }
        return ResponseEntity.ok(clube);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> atualizarClube(@PathVariable Long id, @RequestBody ClubeDto clubeDto) {
        ApiResult<ClubeDto> result = clubeService.atualizar(id, clubeDto);
        return ResponseEntity.status(result.getStatus()).body(result.isSuccess() ? result.getData() : result.getMessage());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deletarClube(@PathVariable Long id) {
        ApiResult<Void> result = clubeService.deletar(id);
        return ResponseEntity.status(result.getStatus()).body(result.isSuccess() ? null : result.getMessage());
    }
}

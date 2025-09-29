package br.com.partidasfutebol.apipartidadefutebol.service;

import br.com.partidasfutebol.apipartidadefutebol.dto.EstadioDto;
import br.com.partidasfutebol.apipartidadefutebol.model.EstadioModel;
import br.com.partidasfutebol.apipartidadefutebol.repository.EstadioRepository;
import br.com.partidasfutebol.apipartidadefutebol.util.ApiResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;

@Service
public class EstadioService {

    // Define UFs válidas do Brasil
    private static final Set<String> UFS_BR = Set.of(
            "AC","AL","AP","AM","BA","CE","DF","ES","GO","MA",
            "MT","MS","MG","PA","PB","PR","PE","PI","RJ","RN",
            "RS","RO","RR","SC","SP","SE","TO"
    );

    @Autowired
    private EstadioRepository estadioRepository;

    // Criar (salvar) estádio
    public ApiResult<EstadioDto> salvar(EstadioDto dto) {
        // Validar nome do estádio (mínimo de 2 letras)
        String nome = dto.getNome_do_estadio() == null ? null : dto.getNome_do_estadio().trim();
        if (nome == null || nome.isEmpty() || nome.length() < 2) {
            return ApiResult.error(HttpStatus.BAD_REQUEST, "Nome do estádio inválido. Informe pelo menos 2 letras.");
        }

        // Normalizar e validar UF do Brasil
        String uf = dto.getEstado_do_estadio() == null ? null : dto.getEstado_do_estadio().trim().toUpperCase();
        if (uf == null || uf.isEmpty() || !UFS_BR.contains(uf)) {
            return ApiResult.error(HttpStatus.BAD_REQUEST, "Estado inválido. Informe a sigla de um estado do Brasil (UF), por exemplo: SP, RJ, MG.");
        }

        // Validar capacidade, se informada
        Integer cap = dto.getCapacidade();
        if (cap != null && cap < 0) {
            return ApiResult.error(HttpStatus.BAD_REQUEST, "Capacidade não pode ser negativa.");
        }

        // Duplicidade de nome (case-insensitive)
        if (estadioRepository.existsByNome_do_estadioIgnoreCase(nome)) {
            return ApiResult.error(HttpStatus.CONFLICT, "Já existe um estádio cadastrado com este nome.");
        }

        // Mapear DTO -> Entidade
        EstadioModel entity = new EstadioModel();
        entity.setNome_do_estadio(nome);
        entity.setEstado_do_estadio(uf);
        entity.setCapacidade(cap);

        EstadioModel saved = estadioRepository.save(entity);

        // Mapear Entidade -> DTO
        EstadioDto result = new EstadioDto();
        result.setNome_do_estadio(saved.getNome_do_estadio());
        result.setEstado_do_estadio(saved.getEstado_do_estadio());
        result.setCapacidade(saved.getCapacidade());
        return ApiResult.success(HttpStatus.CREATED, result);
    }

    // Listar todos
    public List<EstadioModel> listarTodos() {
        return estadioRepository.findAll();
    }

    // Obter por id (ou null)
    public EstadioModel obterPorId(Long id) {
        return estadioRepository.findById(id).orElse(null);
    }

    // Atualizar
    public ApiResult<EstadioDto> atualizar(Long id, EstadioDto dto) {
        EstadioModel existente = estadioRepository.findById(id).orElse(null);
        if (existente == null) {
            return ApiResult.error(HttpStatus.NOT_FOUND, "Estádio não encontrado");
        }

        String nome = dto.getNome_do_estadio() == null ? null : dto.getNome_do_estadio().trim();
        if (nome == null || nome.isEmpty() || nome.length() < 2) {
            return ApiResult.error(HttpStatus.BAD_REQUEST, "Nome do estádio inválido. Informe pelo menos 2 letras.");
        }

        String uf = dto.getEstado_do_estadio() == null ? null : dto.getEstado_do_estadio().trim().toUpperCase();
        if (uf == null || uf.isEmpty() || !UFS_BR.contains(uf)) {
            return ApiResult.error(HttpStatus.BAD_REQUEST, "Estado inválido. Informe a sigla de um estado do Brasil (UF), por exemplo: SP, RJ, MG.");
        }

        Integer cap = dto.getCapacidade();
        if (cap != null && cap < 0) {
            return ApiResult.error(HttpStatus.BAD_REQUEST, "Capacidade não pode ser negativa.");
        }

        if (estadioRepository.existsByNome_do_estadioIgnoreCaseAndIdNot(nome, id)) {
            return ApiResult.error(HttpStatus.CONFLICT, "Já existe um estádio cadastrado com este nome.");
        }

        existente.setNome_do_estadio(nome);
        existente.setEstado_do_estadio(uf);
        existente.setCapacidade(cap);

        EstadioModel salvo = estadioRepository.save(existente);

        EstadioDto result = new EstadioDto();
        result.setNome_do_estadio(salvo.getNome_do_estadio());
        result.setEstado_do_estadio(salvo.getEstado_do_estadio());
        result.setCapacidade(salvo.getCapacidade());
        return ApiResult.success(HttpStatus.OK, result);
    }

    // Deletar
    public ApiResult<Void> deletar(Long id) {
        if (!estadioRepository.existsById(id)) {
            return ApiResult.error(HttpStatus.NOT_FOUND, "Estádio não encontrado");
        }
        estadioRepository.deleteById(id);
        return ApiResult.success(HttpStatus.NO_CONTENT);
    }
}

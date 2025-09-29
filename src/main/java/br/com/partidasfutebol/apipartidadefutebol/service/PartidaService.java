package br.com.partidasfutebol.apipartidadefutebol.service;

import br.com.partidasfutebol.apipartidadefutebol.dto.PartidaDto;
import br.com.partidasfutebol.apipartidadefutebol.model.ClubeModel;
import br.com.partidasfutebol.apipartidadefutebol.model.EstadioModel;
import br.com.partidasfutebol.apipartidadefutebol.model.PartidaModel;
import br.com.partidasfutebol.apipartidadefutebol.repository.ClubeRepository;
import br.com.partidasfutebol.apipartidadefutebol.repository.EstadioRepository;
import br.com.partidasfutebol.apipartidadefutebol.repository.PartidaRepository;
import br.com.partidasfutebol.apipartidadefutebol.util.ApiResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;

@Service
public class PartidaService {

    @Autowired
    private PartidaRepository partidaRepository;
    @Autowired
    private ClubeRepository clubeRepository;
    @Autowired
    private EstadioRepository estadioRepository;

    // Criar partida
    public ApiResult<PartidaDto> salvar(PartidaDto dto) {
        LocalDate data;
        if (dto.getData_da_partida() == null || dto.getData_da_partida().trim().isEmpty()) {
            return ApiResult.error(HttpStatus.BAD_REQUEST, "Data da partida é obrigatória no formato yyyy-MM-dd.");
        }
        try {
            data = LocalDate.parse(dto.getData_da_partida().trim());
        } catch (DateTimeParseException e) {
            return ApiResult.error(HttpStatus.BAD_REQUEST, "Data da partida inválida. Use o formato yyyy-MM-dd.");
        }
        if (data.isAfter(LocalDate.now())) {
            return ApiResult.error(HttpStatus.BAD_REQUEST, "Data da partida não pode ser no futuro.");
        }

        if (dto.getMandante_id() == null || dto.getVisitante_id() == null || dto.getEstadio_id() == null) {
            return ApiResult.error(HttpStatus.BAD_REQUEST, "Mandante, Visitante e Estádio são obrigatórios.");
        }
        if (dto.getMandante_id().equals(dto.getVisitante_id())) {
            return ApiResult.error(HttpStatus.BAD_REQUEST, "Mandante e Visitante devem ser clubes diferentes.");
        }

        ClubeModel mandante = clubeRepository.findById(dto.getMandante_id()).orElse(null);
        if (mandante == null) return ApiResult.error(HttpStatus.NOT_FOUND, "Clube mandante não encontrado");
        ClubeModel visitante = clubeRepository.findById(dto.getVisitante_id()).orElse(null);
        if (visitante == null) return ApiResult.error(HttpStatus.NOT_FOUND, "Clube visitante não encontrado");
        EstadioModel estadio = estadioRepository.findById(dto.getEstadio_id()).orElse(null);
        if (estadio == null) return ApiResult.error(HttpStatus.NOT_FOUND, "Estádio não encontrado");

        PartidaModel entity = new PartidaModel();
        entity.setData_da_partida(data);
        entity.setMandante(mandante);
        entity.setVisitante(visitante);
        entity.setEstadio(estadio);
        entity.setPlacar_mandante(dto.getPlacar_mandante());
        entity.setPlacar_visitante(dto.getPlacar_visitante());
        entity.setAtivo(dto.isAtivo());

        PartidaModel saved = partidaRepository.save(entity);
        return ApiResult.success(HttpStatus.CREATED, toDto(saved));
    }

    public List<PartidaModel> listarTodos() {
        return partidaRepository.findAll();
    }

    public PartidaModel obterPorId(Long id) {
        return partidaRepository.findById(id).orElse(null);
    }

    public ApiResult<PartidaDto> atualizar(Long id, PartidaDto dto) {
        PartidaModel existente = partidaRepository.findById(id).orElse(null);
        if (existente == null) {
            return ApiResult.error(HttpStatus.NOT_FOUND, "Partida não encontrada");
        }

        LocalDate data;
        if (dto.getData_da_partida() == null || dto.getData_da_partida().trim().isEmpty()) {
            return ApiResult.error(HttpStatus.BAD_REQUEST, "Data da partida é obrigatória no formato yyyy-MM-dd.");
        }
        try {
            data = LocalDate.parse(dto.getData_da_partida().trim());
        } catch (DateTimeParseException e) {
            return ApiResult.error(HttpStatus.BAD_REQUEST, "Data da partida inválida. Use o formato yyyy-MM-dd.");
        }
        if (data.isAfter(LocalDate.now())) {
            return ApiResult.error(HttpStatus.BAD_REQUEST, "Data da partida não pode ser no futuro.");
        }

        if (dto.getMandante_id() == null || dto.getVisitante_id() == null || dto.getEstadio_id() == null) {
            return ApiResult.error(HttpStatus.BAD_REQUEST, "Mandante, Visitante e Estádio são obrigatórios.");
        }
        if (dto.getMandante_id().equals(dto.getVisitante_id())) {
            return ApiResult.error(HttpStatus.BAD_REQUEST, "Mandante e Visitante devem ser clubes diferentes.");
        }

        ClubeModel mandante = clubeRepository.findById(dto.getMandante_id()).orElse(null);
        if (mandante == null) return ApiResult.error(HttpStatus.NOT_FOUND, "Clube mandante não encontrado");
        ClubeModel visitante = clubeRepository.findById(dto.getVisitante_id()).orElse(null);
        if (visitante == null) return ApiResult.error(HttpStatus.NOT_FOUND, "Clube visitante não encontrado");
        EstadioModel estadio = estadioRepository.findById(dto.getEstadio_id()).orElse(null);
        if (estadio == null) return ApiResult.error(HttpStatus.NOT_FOUND, "Estádio não encontrado");

        existente.setData_da_partida(data);
        existente.setMandante(mandante);
        existente.setVisitante(visitante);
        existente.setEstadio(estadio);
        existente.setPlacar_mandante(dto.getPlacar_mandante());
        existente.setPlacar_visitante(dto.getPlacar_visitante());
        existente.setAtivo(dto.isAtivo());

        PartidaModel salvo = partidaRepository.save(existente);
        return ApiResult.success(HttpStatus.OK, toDto(salvo));
    }

    public ApiResult<Void> deletar(Long id) {
        if (!partidaRepository.existsById(id)) {
            return ApiResult.error(HttpStatus.NOT_FOUND, "Partida não encontrada");
        }
        partidaRepository.deleteById(id);
        return ApiResult.success(HttpStatus.NO_CONTENT);
    }

    private PartidaDto toDto(PartidaModel model) {
        PartidaDto dto = new PartidaDto();
        dto.setData_da_partida(model.getData_da_partida() != null ? model.getData_da_partida().toString() : null);
        dto.setMandante_id(model.getMandante() != null ? model.getMandante().getId() : null);
        dto.setVisitante_id(model.getVisitante() != null ? model.getVisitante().getId() : null);
        dto.setEstadio_id(model.getEstadio() != null ? model.getEstadio().getId() : null);
        dto.setPlacar_mandante(model.getPlacar_mandante());
        dto.setPlacar_visitante(model.getPlacar_visitante());
        dto.setAtivo(model.isAtivo());
        return dto;
    }
}

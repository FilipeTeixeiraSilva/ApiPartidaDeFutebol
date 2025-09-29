package br.com.partidasfutebol.apipartidadefutebol.service;

import br.com.partidasfutebol.apipartidadefutebol.dto.ClubeDto;
import br.com.partidasfutebol.apipartidadefutebol.model.ClubeModel;
import br.com.partidasfutebol.apipartidadefutebol.repository.ClubeRepository;
import br.com.partidasfutebol.apipartidadefutebol.util.ApiResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Set;

@Service
public class ClubeService {

    //define clu criado apenas para os estados do Brasil
    private static final Set<String> UFS_BR = Set.of(
            "AC","AL","AP","AM","BA","CE","DF","ES","GO","MA",
            "MT","MS","MG","PA","PB","PR","PE","PI","RJ","RN",
            "RS","RO","RR","SC","SP","SE","TO"
    );

    @Autowired
    private ClubeRepository clubeRepository;

    public ApiResult<ClubeDto> salvar(ClubeDto clubeDto){
        // Validar nome do clube (mínimo de 2 letras)
        String nome = clubeDto.getNome_do_clube() == null ? null : clubeDto.getNome_do_clube().trim();
        if (nome == null || nome.isEmpty() || nome.length() < 2) {
            return ApiResult.error(HttpStatus.BAD_REQUEST, "Nome do clube inválido. Informe pelo menos 2 letras.");
        }

        // Normalizar e validar UF do Brasil
        String uf = clubeDto.getEstado_do_clube() == null ? null : clubeDto.getEstado_do_clube().trim().toUpperCase();
        if (uf == null || uf.isEmpty() || !UFS_BR.contains(uf)) {
            return ApiResult.error(HttpStatus.BAD_REQUEST, "Estado inválido. Informe a sigla de um estado do Brasil (UF), por exemplo: SP, RJ, MG.");
        }

        // Validar data de fundação (obrigatória, formato yyyy-MM-dd e não pode ser futura)
        if (clubeDto.getData_de_fundacao() == null || clubeDto.getData_de_fundacao().trim().isEmpty()) {
            return ApiResult.error(HttpStatus.BAD_REQUEST, "Data de fundação é obrigatória no formato yyyy-MM-dd.");
        }
        LocalDate dataFundacao;
        try {
            dataFundacao = LocalDate.parse(clubeDto.getData_de_fundacao().trim());
        } catch (DateTimeParseException e) {
            return ApiResult.error(HttpStatus.BAD_REQUEST, "Data de fundação inválida. Use o formato yyyy-MM-dd.");
        }
        if (dataFundacao.isAfter(LocalDate.now())) {
            return ApiResult.error(HttpStatus.BAD_REQUEST, "Data de fundação não pode ser no futuro.");
        }

        // Verificar duplicidade de nome (case-insensitive)
        if (clubeRepository.existsByNome_do_clubeIgnoreCase(nome)) {
            return ApiResult.error(HttpStatus.CONFLICT, "Já existe um clube cadastrado com este nome.");
        }

        // Mapear DTO para Entidade
        ClubeModel entity = new ClubeModel();
        entity.setNome_do_clube(nome);
        entity.setEstado_do_clube(uf);
        entity.setData_de_fundacao(dataFundacao);
        entity.setAtivo(clubeDto.isAtivo());

        // Persistir entidade
        ClubeModel saved = clubeRepository.save(entity);

        // Mapear de volta para DTO (sem id, pois o DTO não o define)
        ClubeDto result = new ClubeDto();
        result.setNome_do_clube(saved.getNome_do_clube());
        result.setEstado_do_clube(saved.getEstado_do_clube());
        result.setData_de_fundacao(saved.getData_de_fundacao() != null ? saved.getData_de_fundacao().toString() : null);
        result.setAtivo(saved.isAtivo());
        return ApiResult.success(HttpStatus.CREATED, result);
    }

    // Listar todos os clubes
    public List<ClubeModel> listarTodos() {
        return clubeRepository.findAll();
    }

    // Obter um clube por id (retorna null se não encontrado)
    public ClubeModel obterPorId(Long id) {
        return clubeRepository.findById(id).orElse(null);
    }

    // Atualizar um clube existente
    public ApiResult<ClubeDto> atualizar(Long id, ClubeDto clubeDto) {
        ClubeModel existente = clubeRepository.findById(id).orElse(null);
        if (existente == null) {
            return ApiResult.error(HttpStatus.NOT_FOUND, "Clube não encontrado");
        }

        // Validar nome do clube (mínimo de 2 letras)
        String nome = clubeDto.getNome_do_clube() == null ? null : clubeDto.getNome_do_clube().trim();
        if (nome == null || nome.isEmpty() || nome.length() < 2) {
            return ApiResult.error(HttpStatus.BAD_REQUEST, "Nome do clube inválido. Informe pelo menos 2 letras.");
        }

        // Normalizar e validar UF do Brasil
        String uf = clubeDto.getEstado_do_clube() == null ? null : clubeDto.getEstado_do_clube().trim().toUpperCase();
        if (uf == null || uf.isEmpty() || !UFS_BR.contains(uf)) {
            return ApiResult.error(HttpStatus.BAD_REQUEST, "Estado inválido. Informe a sigla de um estado do Brasil (UF), por exemplo: SP, RJ, MG.");
        }

        // Validar data de fundação (obrigatória, formato yyyy-MM-dd e não pode ser futura)
        if (clubeDto.getData_de_fundacao() == null || clubeDto.getData_de_fundacao().trim().isEmpty()) {
            return ApiResult.error(HttpStatus.BAD_REQUEST, "Data de fundação é obrigatória no formato yyyy-MM-dd.");
        }
        LocalDate dataFundacao;
        try {
            dataFundacao = LocalDate.parse(clubeDto.getData_de_fundacao().trim());
        } catch (java.time.format.DateTimeParseException e) {
            return ApiResult.error(HttpStatus.BAD_REQUEST, "Data de fundação inválida. Use o formato yyyy-MM-dd.");
        }
        if (dataFundacao.isAfter(LocalDate.now())) {
            return ApiResult.error(HttpStatus.BAD_REQUEST, "Data de fundação não pode ser no futuro.");
        }

        // Verificar duplicidade de nome para outros registros
        if (clubeRepository.existsByNome_do_clubeIgnoreCaseAndIdNot(nome, id)) {
            return ApiResult.error(HttpStatus.CONFLICT, "Já existe um clube cadastrado com este nome.");
        }

        // Atualizar campos e persistir
        existente.setNome_do_clube(nome);
        existente.setEstado_do_clube(uf);
        existente.setData_de_fundacao(dataFundacao);
        existente.setAtivo(clubeDto.isAtivo());

        ClubeModel salvo = clubeRepository.save(existente);

        ClubeDto result = new ClubeDto();
        result.setNome_do_clube(salvo.getNome_do_clube());
        result.setEstado_do_clube(salvo.getEstado_do_clube());
        result.setData_de_fundacao(salvo.getData_de_fundacao() != null ? salvo.getData_de_fundacao().toString() : null);
        result.setAtivo(salvo.isAtivo());
        return ApiResult.success(HttpStatus.OK, result);
    }

    // Deletar clube por id
    public ApiResult<Void> deletar(Long id) {
        if (!clubeRepository.existsById(id)) {
            return ApiResult.error(HttpStatus.NOT_FOUND, "Clube não encontrado");
        }
        clubeRepository.deleteById(id);
        return ApiResult.success(HttpStatus.NO_CONTENT);
    }
}

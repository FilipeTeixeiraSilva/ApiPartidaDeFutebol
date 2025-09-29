package br.com.partidasfutebol.apipartidadefutebol.dto;

import lombok.Data;

@Data
public class EstadioDto {
    private String nome_do_estadio;
    private String estado_do_estadio;
    private Integer capacidade; // opcional; se informado, deve ser >= 0
}

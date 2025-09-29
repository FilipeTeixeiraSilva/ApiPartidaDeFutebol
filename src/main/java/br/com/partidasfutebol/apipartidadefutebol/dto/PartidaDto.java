package br.com.partidasfutebol.apipartidadefutebol.dto;

import lombok.Data;

@Data
public class PartidaDto {
    private String data_da_partida; // yyyy-MM-dd
    private Long mandante_id;
    private Long visitante_id;
    private Long estadio_id;
    private Integer placar_mandante;
    private Integer placar_visitante;
    private boolean ativo;
}

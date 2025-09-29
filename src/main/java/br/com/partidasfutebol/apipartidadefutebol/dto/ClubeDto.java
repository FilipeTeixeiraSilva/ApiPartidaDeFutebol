package br.com.partidasfutebol.apipartidadefutebol.dto;

import lombok.Data;

@Data
public class ClubeDto {
    private String nome_do_clube;
    private String estado_do_clube;
    private String data_de_fundacao;
    private boolean ativo;
}

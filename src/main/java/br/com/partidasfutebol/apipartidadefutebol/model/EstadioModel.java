package br.com.partidasfutebol.apipartidadefutebol.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "estadio")
@Data
public class EstadioModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nome_do_estadio", nullable = false, length = 50 )
    private String nome_do_estadio;

    @Column(name = "estado_do_estadio", nullable = false, length = 2 )
    private  String estado_do_estadio;

    private Integer capacidade;
}
